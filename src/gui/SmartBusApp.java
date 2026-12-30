package gui;

import algorithms.BinarySearch;
import algorithms.LinearSearch;
import algorithms.MergeSort;
import algorithms.QuickSort;
import datastructures.Queue;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Line;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;
import javafx.util.StringConverter;
import models.Bus;
import models.Journey;
import models.Passenger;
import models.Route;
import models.Ticket;
import services.BusService;
import services.PassengerService;
import services.RouteService;
import services.TicketService;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;

public class SmartBusApp extends Application {

    private final BusService busService = new BusService();
    private final PassengerService passengerService = new PassengerService();
    private final RouteService routeService = new RouteService();
    private final TicketService ticketService =
            new TicketService(busService, passengerService, routeService);

    private final StackPane viewHost = new StackPane();
    private final VBox toastHost = new VBox(8);
    private final Map<String, Button> navigationButtons = new LinkedHashMap<>();
    private String activeView = "dashboard";

    @Override
    public void start(Stage stage) {
        seedData();

        BorderPane shell = new BorderPane();
        shell.setLeft(buildSidebar());
        shell.setCenter(viewHost);
        shell.getStyleClass().add("shell");

        toastHost.setAlignment(Pos.BOTTOM_RIGHT);
        toastHost.setPadding(new Insets(0, 26, 24, 0));
        toastHost.setMouseTransparent(true);

        StackPane root = new StackPane(shell, toastHost);
        StackPane.setAlignment(toastHost, Pos.BOTTOM_RIGHT);
        Scene scene = new Scene(root, 1200, 700);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());

        stage.initStyle(StageStyle.DECORATED);
        stage.setTitle("SmartBus | Reservation & Route Management");
        stage.setMinWidth(960);
        stage.setMinHeight(600);
        stage.setScene(scene);
        showView("dashboard");
        stage.centerOnScreen();
        stage.show();
    }

    private void seedData() {
        busService.addBus(new Bus(101, "KHI-204", "Executive", 42));
        busService.addBus(new Bus(102, "LHR-118", "Luxury", 36));
        busService.addBus(new Bus(103, "ISB-307", "Business", 40));
        busService.addBus(new Bus(104, "KHI-512", "Standard", 45));

        passengerService.addPassenger(
                new Passenger(201, "Ayesha Khan", "+92 300 1234567", "ayesha.khan@example.com"));
        passengerService.addPassenger(
                new Passenger(202, "Hamza Ali", "+92 321 2345678", "hamza.ali@example.com"));
        passengerService.addPassenger(
                new Passenger(203, "Sana Ahmed", "+92 333 3456789", "sana.ahmed@example.com"));
        passengerService.addPassenger(
                new Passenger(204, "Usman Raza", "+92 312 4567890", "usman.raza@example.com"));

        routeService.addRoute(new Route(301, "Karachi", "Lahore", 1210, 17.5, 7200));
        routeService.addRoute(new Route(302, "Lahore", "Islamabad", 375, 4.5, 2600));
        routeService.addRoute(new Route(303, "Karachi", "Hyderabad", 165, 2.5, 900));
        routeService.addRoute(new Route(304, "Islamabad", "Murree", 65, 1.8, 750));

        busService.updateBusItinerary(101,
                List.of("Hyderabad", "Karachi", "Lahore", "Islamabad"));
        busService.updateBusItinerary(102,
                List.of("Karachi", "Lahore", "Islamabad", "Murree"));
        busService.updateBusItinerary(103,
                List.of("Lahore", "Islamabad", "Murree"));
        busService.updateBusItinerary(104,
                List.of("Karachi", "Hyderabad"));

        ticketService.bookJourney(201, 101, "Hyderabad", "Islamabad", 1);
        ticketService.bookJourney(202, 102, "Karachi", "Islamabad", 1);
        ticketService.bookJourney(203, 103, "Islamabad", "Murree", 1);
        ticketService.bookJourney(204, 104, "Karachi", "Hyderabad", 1);
    }

    private VBox buildSidebar() {
        VBox sidebar = new VBox(8);
        sidebar.getStyleClass().add("sidebar");
        sidebar.setPadding(new Insets(28, 16, 20, 16));
        sidebar.setPrefWidth(244);

        Label brand = new Label("SmartBus");
        brand.getStyleClass().add("brand");
        Label brandCaption = new Label("RESERVATION SYSTEM");
        brandCaption.getStyleClass().add("brand-caption");
        VBox brandBlock = new VBox(5, brand, brandCaption);
        brandBlock.setPadding(new Insets(4, 12, 30, 12));

        Label sectionLabel = new Label("WORKSPACE");
        sectionLabel.getStyleClass().add("sidebar-section");
        sidebar.getChildren().addAll(brandBlock, sectionLabel);

        addNavigation(sidebar, "dashboard", "Overview", "01");
        addNavigation(sidebar, "buses", "Bus management", "02");
        addNavigation(sidebar, "passengers", "Passengers", "03");
        addNavigation(sidebar, "routes", "Routes & network", "04");
        addNavigation(sidebar, "tickets", "Ticket management", "05");
        addNavigation(sidebar, "waiting", "Waiting list", "06");

        Label footer = new Label("SMARTBUS  •  OPERATIONS");
        footer.getStyleClass().add("sidebar-footer");
        VBox.setVgrow(footer, Priority.ALWAYS);
        footer.setAlignment(Pos.BOTTOM_LEFT);
        sidebar.getChildren().add(footer);
        return sidebar;
    }

    private void addNavigation(VBox sidebar, String key, String title, String number) {
        Label numeral = new Label(number);
        numeral.getStyleClass().add("nav-number");
        Label text = new Label(title);
        text.getStyleClass().add("nav-label");
        HBox content = new HBox(12, numeral, text);
        content.setAlignment(Pos.CENTER_LEFT);

        Button button = new Button();
        button.setGraphic(content);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.getStyleClass().add("nav-button");
        button.setOnAction(event -> showView(key));
        enableHoverScale(button, 1.015);
        navigationButtons.put(key, button);
        sidebar.getChildren().add(button);
    }

    private void showView(String key) {
        activeView = key;
        navigationButtons.forEach((view, button) ->
                button.pseudoClassStateChanged(javafx.css.PseudoClass.getPseudoClass("selected"),
                        view.equals(key)));

        Node next;
        switch (key) {
            case "buses":
                next = buildBusView();
                break;
            case "passengers":
                next = buildPassengerView();
                break;
            case "routes":
                next = buildRouteView();
                break;
            case "tickets":
                next = buildTicketView();
                break;
            case "waiting":
                next = buildWaitingView();
                break;
            default:
                next = buildDashboard();
                activeView = "dashboard";
                break;
        }

        ScrollPane pageScroll = new ScrollPane(next);
        pageScroll.setFitToWidth(true);
        pageScroll.setPannable(true);
        pageScroll.getStyleClass().add("page-scroll");
        viewHost.getChildren().setAll(pageScroll);
        FadeTransition fade = new FadeTransition(Duration.millis(230), pageScroll);
        fade.setFromValue(0);
        fade.setToValue(1);
        TranslateTransition translate = new TranslateTransition(Duration.millis(230), pageScroll);
        translate.setFromY(9);
        translate.setToY(0);
        new ParallelTransition(fade, translate).play();
    }

    private Node buildDashboard() {
        int totalCapacity = 0;
        int availableSeats = 0;
        for (Bus bus : busService.getAllBuses()) {
            totalCapacity += bus.getTotalSeats();
            availableSeats += bus.getAvailableSeats();
        }
        int bookedSeats = totalCapacity - availableSeats;
        double occupancy = totalCapacity == 0 ? 0 : (double) bookedSeats / totalCapacity;

        HBox stats = new HBox(16,
                statCard("TOTAL BUSES", String.valueOf(busService.getBusCount()), "Active fleet"),
                statCard("PASSENGERS", String.valueOf(passengerService.getPassengerCount()), "Registered records"),
                statCard("ROUTES", String.valueOf(routeService.getRouteCount()), "Connected routes"),
                statCard("TICKETS", String.valueOf(ticketService.getTicketCount()), "All statuses"));
        for (Node stat : stats.getChildren()) {
            HBox.setHgrow(stat, Priority.ALWAYS);
        }

        Label capacityTitle = new Label("Fleet seat capacity");
        capacityTitle.getStyleClass().add("card-title");
        Label capacityDescription = new Label("Live occupancy across all registered buses");
        capacityDescription.getStyleClass().add("muted");
        ProgressBar occupancyBar = new ProgressBar(occupancy);
        occupancyBar.setMaxWidth(Double.MAX_VALUE);
        occupancyBar.getStyleClass().add("occupancy-bar");
        Label occupancyText = new Label(bookedSeats + " booked  ·  "
                + String.format("%.0f", occupancy * 100) + "% occupied");
        occupancyText.getStyleClass().add("occupancy-label");
        HBox capacityNumbers = new HBox(30,
                metric("Total capacity", totalCapacity + " seats"),
                metric("Available", availableSeats + " seats"),
                metric("Booked", bookedSeats + " seats"));
        VBox capacityCard = SmartBusViewBuilder.card(
                new HBox(headingGroup(capacityTitle, capacityDescription), spacer(),
                        smallTag("LIVE FLEET")),
                occupancyBar, occupancyText, capacityNumbers);

        Label actionsTitle = new Label("Quick actions");
        actionsTitle.getStyleClass().add("card-title");
        Button book = SmartBusViewBuilder.button("Book a ticket", "button-primary");
        Button addBus = SmartBusViewBuilder.button("Add a bus", "button-secondary");
        Button addRoute = SmartBusViewBuilder.button("Add a route", "button-secondary");
        book.setOnAction(event -> showView("tickets"));
        addBus.setOnAction(event -> {
            showView("buses");
            Platform.runLater(this::addBus);
        });
        addRoute.setOnAction(event -> {
            showView("routes");
            Platform.runLater(this::addRoute);
        });
        enableHoverScale(book, 1.025);
        enableHoverScale(addBus, 1.025);
        enableHoverScale(addRoute, 1.025);
        HBox actionButtons = new HBox(10, book, addBus, addRoute);
        VBox actions = SmartBusViewBuilder.card(actionsTitle,
                new Label("Common tasks, ready when you are."),
                actionButtons);
        actions.getStyleClass().add("quick-actions-card");

        return SmartBusViewBuilder.page("Dashboard", "A real-time snapshot of your SmartBus operations.",
                stats, capacityCard, actions);
    }

    private VBox statCard(String title, String value, String caption) {
        Label eyebrow = new Label(title);
        eyebrow.getStyleClass().add("stat-eyebrow");
        Label number = new Label(value);
        number.getStyleClass().add("stat-number");
        Label hint = new Label(caption);
        hint.getStyleClass().add("muted");
        VBox card = SmartBusViewBuilder.card(eyebrow, number, hint);
        card.getStyleClass().add("stat-card");
        enableHoverScale(card, 1.018);
        return card;
    }

    private Node buildBusView() {
        TableView<Bus> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.getColumns().add(column("ID", "busId", 75));
        table.getColumns().add(column("Bus number", "busNumber", 135));
        table.getColumns().add(column("Type", "busType", 115));
        table.getColumns().add(column("Total seats", "totalSeats", 100));
        table.getColumns().add(column("Available", "availableSeats", 105));
        table.getColumns().add(column("Booked", "bookedSeats", 95));
        TableColumn<Bus, String> stops = new TableColumn<>("Ordered stops");
        stops.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(
                        String.join(" → ", cell.getValue().getRouteStops())));
        stops.setPrefWidth(250);
        table.getColumns().add(stops);
        table.setItems(FXCollections.observableArrayList(busService.getAllBuses()));
        table.setPlaceholder(new Label("No buses registered yet."));

        TextField search = searchField("Enter bus ID");
        ComboBox<String> method = new ComboBox<>(
                FXCollections.observableArrayList("Linear Search", "Binary Search"));
        method.getSelectionModel().selectFirst();
        Button find = SmartBusViewBuilder.button("Search", "button-secondary");
        Button clear = SmartBusViewBuilder.button("Clear", "button-quiet");
        find.setOnAction(event -> searchBus(table, search, method.getValue()));
        clear.setOnAction(event -> {
            search.clear();
            table.setItems(FXCollections.observableArrayList(busService.getAllBuses()));
        });
        Button merge = SmartBusViewBuilder.button("Merge sort", "button-secondary");
        Button quick = SmartBusViewBuilder.button("Quick sort", "button-secondary");
        merge.setOnAction(event -> {
            Bus[] sorted = busService.getAllBuses();
            MergeSort.sort(sorted);
            table.setItems(FXCollections.observableArrayList(sorted));
            notifyUser("Fleet sorted by ID using Merge Sort.", false);
        });
        quick.setOnAction(event -> {
            Bus[] sorted = busService.getAllBuses();
            QuickSort.sort(sorted);
            table.setItems(FXCollections.observableArrayList(sorted));
            notifyUser("Fleet sorted by ID using Quick Sort.", false);
        });
        Button add = SmartBusViewBuilder.button("＋  Add bus", "button-primary");
        Button update = SmartBusViewBuilder.button("Update selected", "button-secondary");
        Button delete = SmartBusViewBuilder.button("Delete selected", "button-danger");
        add.setOnAction(event -> addBus());
        update.setOnAction(event -> updateBus(table.getSelectionModel().getSelectedItem()));
        delete.setOnAction(event -> deleteBus(table.getSelectionModel().getSelectedItem()));

        HBox searchTools = SmartBusViewBuilder.toolbar(method, search, find, clear);
        SmartBusViewBuilder.grow(search);
        HBox tableActions = SmartBusViewBuilder.toolbar(merge, quick, spacer(), add, update, delete);
        VBox panel = SmartBusViewBuilder.card(searchTools, tableActions, table);
        VBox.setVgrow(table, Priority.ALWAYS);
        return SmartBusViewBuilder.page("Bus management",
                "Manage fleet records, search by ID, and compare sorting algorithms.", panel);
    }

    private void searchBus(TableView<Bus> table, TextField input, String method) {
        Integer id = parseId(input.getText(), "bus ID");
        if (id == null) {
            return;
        }
        Bus found;
        if ("Binary Search".equals(method)) {
            Bus[] sorted = busService.getAllBuses();
            MergeSort.sort(sorted);
            found = BinarySearch.search(sorted, id);
        } else {
            found = busService.searchBus(id);
        }
        showSearchResult(table, found, "Bus");
    }

    private void addBus() {
        Map<String, String> values = showForm("Add bus",
                new FieldSpec("Bus ID", "id", "", 1),
                new FieldSpec("Bus number", "number", "", null),
                new FieldSpec("Bus type", "type", "", null),
                new FieldSpec("Total seats", "seats", "", 1),
                new FieldSpec("Ordered stops (comma-separated)", "stops", "", null));
        if (values == null) {
            return;
        }
        List<String> stops = parseStops(values.get("stops"));
        if (!isValidBusItinerary(stops)) {
            notifyUser("Stops must follow existing connected routes in travel order.", true);
            return;
        }
        Bus bus = new Bus(Integer.parseInt(values.get("id")), values.get("number"),
                values.get("type"), Integer.parseInt(values.get("seats")));
        bus.setRouteStops(stops);
        if (busService.addBus(bus)) {
            notifyUser("Bus " + bus.getBusNumber() + " added.", false);
            refreshCurrentView();
        } else {
            notifyUser("Could not add bus. Check that the ID is unique and fleet capacity is available.", true);
        }
    }

    private void updateBus(Bus bus) {
        if (bus == null) {
            notifyUser("Select a bus to update.", true);
            return;
        }
        Map<String, String> values = showForm("Update bus #" + bus.getBusId(),
                new FieldSpec("Bus number", "number", bus.getBusNumber(), null),
                new FieldSpec("Bus type", "type", bus.getBusType(), null),
                new FieldSpec("Total seats", "seats", String.valueOf(bus.getTotalSeats()),
                        Math.max(1, ticketService.getHighestBookedSeatNumber(bus.getBusId()))),
                new FieldSpec("Ordered stops (comma-separated)", "stops",
                        String.join(", ", bus.getRouteStops()), null));
        if (values == null) {
            return;
        }
        List<String> stops = parseStops(values.get("stops"));
        if (!isValidBusItinerary(stops)) {
            notifyUser("Stops must follow existing connected routes in travel order.", true);
            return;
        }
        boolean updated = busService.updateBus(bus.getBusId(), values.get("number"),
                values.get("type"), Integer.parseInt(values.get("seats")));
        updated = updated && busService.updateBusItinerary(bus.getBusId(), stops);
        notifyUser(updated ? "Bus updated." : "Bus could not be updated.", !updated);
        refreshCurrentView();
    }

    private void deleteBus(Bus bus) {
        if (bus == null) {
            notifyUser("Select a bus to delete.", true);
            return;
        }
        if (confirm("Delete bus " + bus.getBusNumber() + "?", "This removes the bus record.")) {
            boolean deleted = busService.deleteBus(bus.getBusId());
            notifyUser(deleted ? "Bus deleted." : "Bus was not found.", !deleted);
            refreshCurrentView();
        }
    }

    private Node buildPassengerView() {
        TableView<Passenger> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.getColumns().add(column("ID", "passengerId", 75));
        table.getColumns().add(column("Name", "name", 175));
        table.getColumns().add(column("Phone number", "phoneNumber", 155));
        table.getColumns().add(column("Email", "email", 230));
        table.setItems(FXCollections.observableArrayList(passengerService.getAllPassengers()));
        table.setPlaceholder(new Label("No passengers registered yet."));

        TextField search = searchField("Enter passenger ID");
        Button find = SmartBusViewBuilder.button("Search", "button-secondary");
        Button clear = SmartBusViewBuilder.button("Clear", "button-quiet");
        find.setOnAction(event -> {
            Integer id = parseId(search.getText(), "passenger ID");
            if (id != null) {
                showSearchResult(table, passengerService.findPassenger(id), "Passenger");
            }
        });
        clear.setOnAction(event -> {
            search.clear();
            table.setItems(FXCollections.observableArrayList(passengerService.getAllPassengers()));
        });
        Button add = SmartBusViewBuilder.button("＋  Add passenger", "button-primary");
        Button update = SmartBusViewBuilder.button("Update selected", "button-secondary");
        Button delete = SmartBusViewBuilder.button("Delete selected", "button-danger");
        add.setOnAction(event -> addPassenger());
        update.setOnAction(event -> updatePassenger(table.getSelectionModel().getSelectedItem()));
        delete.setOnAction(event -> deletePassenger(table.getSelectionModel().getSelectedItem()));

        HBox searchTools = SmartBusViewBuilder.toolbar(search, find, clear, spacer(), add, update, delete);
        SmartBusViewBuilder.grow(search);
        VBox panel = SmartBusViewBuilder.card(searchTools, table);
        VBox.setVgrow(table, Priority.ALWAYS);
        return SmartBusViewBuilder.page("Passenger management",
                "Maintain passenger contact records and find them quickly by ID.", panel);
    }

    private void addPassenger() {
        Map<String, String> values = showForm("Add passenger",
                new FieldSpec("Passenger ID", "id", "", 1),
                new FieldSpec("Full name", "name", "", null),
                new FieldSpec("Phone number", "phone", "", null),
                new FieldSpec("Email", "email", "", null));
        if (values == null) {
            return;
        }
        Passenger passenger = new Passenger(Integer.parseInt(values.get("id")),
                values.get("name"), values.get("phone"), values.get("email"));
        if (passengerService.addPassenger(passenger)) {
            notifyUser("Passenger added.", false);
            refreshCurrentView();
        } else {
            notifyUser("Could not add passenger. Check that the ID is unique and capacity is available.", true);
        }
    }

    private void updatePassenger(Passenger passenger) {
        if (passenger == null) {
            notifyUser("Select a passenger to update.", true);
            return;
        }
        Map<String, String> values = showForm("Update passenger #" + passenger.getPassengerId(),
                new FieldSpec("Full name", "name", passenger.getName(), null),
                new FieldSpec("Phone number", "phone", passenger.getPhoneNumber(), null),
                new FieldSpec("Email", "email", passenger.getEmail(), null));
        if (values == null) {
            return;
        }
        boolean updated = passengerService.updatePassenger(passenger.getPassengerId(),
                values.get("name"), values.get("phone"), values.get("email"));
        notifyUser(updated ? "Passenger updated." : "Passenger could not be updated.", !updated);
        refreshCurrentView();
    }

    private void deletePassenger(Passenger passenger) {
        if (passenger == null) {
            notifyUser("Select a passenger to delete.", true);
            return;
        }
        if (confirm("Delete " + passenger.getName() + "?", "This removes the passenger record.")) {
            boolean deleted = passengerService.deletePassenger(passenger.getPassengerId());
            notifyUser(deleted ? "Passenger deleted." : "Passenger was not found.", !deleted);
            refreshCurrentView();
        }
    }

    private Node buildRouteView() {
        TableView<Route> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.getColumns().add(column("ID", "routeId", 55));
        table.getColumns().add(column("Source", "source", 92));
        table.getColumns().add(column("Destination", "destination", 100));
        table.getColumns().add(numberColumn("Distance (km)", "distance", 95, " km"));
        table.getColumns().add(numberColumn("Travel time (hours)", "travelTime", 116, " hours"));
        table.getColumns().add(numberColumn("Fare", "fare", 90, "Rs. "));
        table.setItems(FXCollections.observableArrayList(routeService.getAllRoutes()));
        table.setPlaceholder(new Label("No routes registered yet."));

        TextField search = searchField("Route ID");
        ComboBox<String> method = new ComboBox<>(
                FXCollections.observableArrayList("Linear Search", "Binary Search"));
        method.getSelectionModel().selectFirst();
        Button find = SmartBusViewBuilder.button("Search", "button-secondary");
        find.setOnAction(event -> searchRoute(table, search, method.getValue()));
        Button clear = SmartBusViewBuilder.button("Clear", "button-quiet");
        clear.setOnAction(event -> {
            search.clear();
            table.setItems(FXCollections.observableArrayList(routeService.getAllRoutes()));
        });
        Button add = SmartBusViewBuilder.button("＋  Add route", "button-primary");
        Button sort = SmartBusViewBuilder.button("Merge sort", "button-secondary");
        add.setOnAction(event -> addRoute());
        sort.setOnAction(event -> {
            Route[] routes = routeService.getAllRoutes();
            MergeSort.sortRoutes(routes);
            table.setItems(FXCollections.observableArrayList(routes));
            notifyUser("Routes sorted by ID using Merge Sort.", false);
        });
        HBox tools = SmartBusViewBuilder.toolbar(method, search, find, clear, spacer(), sort, add);
        SmartBusViewBuilder.grow(search);
        VBox routeTableCard = SmartBusViewBuilder.card(tools, table);
        VBox.setVgrow(table, Priority.ALWAYS);

        List<String> cities = getRouteCities();
        ComboBox<Bus> busChoice = new ComboBox<>(
                FXCollections.observableArrayList(busService.getAllBuses()));
        busChoice.setConverter(new StringConverter<Bus>() {
            @Override
            public String toString(Bus bus) {
                return bus == null ? "" : bus.getBusNumber() + "  ·  "
                        + String.join(" → ", bus.getRouteStops());
            }

            @Override
            public Bus fromString(String value) {
                return null;
            }
        });
        busChoice.setPromptText("Select bus");
        busChoice.setMaxWidth(Double.MAX_VALUE);
        if (!busChoice.getItems().isEmpty()) {
            busChoice.getSelectionModel().selectFirst();
        }

        TextField startCity = searchField("Starting city");
        TextField destinationCity = searchField("Destination city");
        Bus initialBus = busChoice.getValue();
        if (initialBus != null && initialBus.getRouteStops().size() >= 2) {
            startCity.setText(initialBus.getRouteStops().get(0));
            destinationCity.setText(initialBus.getRouteStops().get(
                    initialBus.getRouteStops().size() - 1));
        }

        Label graphTitle = new Label("Route network map");
        graphTitle.getStyleClass().add("card-title");
        Label graphHint = new Label("Connected cities · edge labels show route distances");
        graphHint.getStyleClass().add("muted");
        TextArea graphText = new TextArea(routeService.getGraph().displayGraph());
        graphText.setEditable(false);
        graphText.setWrapText(true);
        graphText.setPrefRowCount(4);
        graphText.setMaxHeight(110);
        graphText.getStyleClass().add("graph-text");

        Button runBfs = SmartBusViewBuilder.button("Run BFS", "button-primary");
        HBox bfsTools = SmartBusViewBuilder.toolbar(busChoice, startCity, destinationCity, runBfs);
        busChoice.setPrefWidth(250);
        startCity.setPrefWidth(165);
        destinationCity.setPrefWidth(165);
        Label busItinerary = new Label(initialBus == null
                ? "Select a bus to see its ordered route."
                : "Bus route: " + String.join("  →  ", initialBus.getRouteStops()));
        busItinerary.getStyleClass().add("muted");
        SmartBusViewBuilder.grow(startCity);
        SmartBusViewBuilder.grow(destinationCity);
        HBox bfsNodes = new HBox(8);
        bfsNodes.setAlignment(Pos.CENTER_LEFT);
        bfsNodes.getStyleClass().add("bfs-nodes");
        Label bfsCaption = new Label("Choose endpoints to trace the BFS route.");
        bfsCaption.getStyleClass().add("muted");
        Map<String, Label> cityNodes = new LinkedHashMap<>();
        Map<String, Line> routeLines = new LinkedHashMap<>();
        Pane networkMap = buildNetworkMap(cities, cityNodes, routeLines);
        runBfs.setOnAction(event -> runBfs(busChoice.getValue(),
                startCity.getText(), destinationCity.getText(),
                cityNodes, routeLines, bfsNodes, bfsCaption));
        busChoice.valueProperty().addListener((observable, oldBus, bus) -> {
            if (bus == null || bus.getRouteStops().size() < 2) {
                startCity.clear();
                destinationCity.clear();
                busItinerary.setText("Selected bus has no complete route itinerary.");
            } else {
                startCity.setText(bus.getRouteStops().get(0));
                destinationCity.setText(bus.getRouteStops().get(bus.getRouteStops().size() - 1));
                busItinerary.setText("Bus route: " + String.join("  →  ", bus.getRouteStops()));
            }
            runBfs(busChoice.getValue(), startCity.getText(), destinationCity.getText(),
                    cityNodes, routeLines, bfsNodes, bfsCaption);
        });
        VBox graphCard = SmartBusViewBuilder.card(
                new VBox(4, graphTitle, graphHint),
                new Label("Select bus and journey"), bfsTools, busItinerary, bfsCaption,
                networkMap, new Label("Traversal order"), bfsNodes,
                new Label("Graph adjacency list"), graphText);
        graphCard.getStyleClass().add("route-map-card");

        runBfs(busChoice.getValue(), startCity.getText(), destinationCity.getText(),
                cityNodes, routeLines, bfsNodes, bfsCaption);
        VBox split = new VBox(16, routeTableCard, graphCard);
        VBox.setVgrow(routeTableCard, Priority.ALWAYS);
        return SmartBusViewBuilder.page("Routes & network",
                "Manage journey details and explore connected cities with breadth-first search.", split);
    }

    private Pane buildNetworkMap(List<String> cities, Map<String, Label> cityNodes,
                                 Map<String, Line> routeLines) {
        Pane map = new Pane();
        map.getStyleClass().add("route-map");
        int columns = 3;
        int rows = Math.max(1, (cities.size() + columns - 1) / columns);
        map.setPrefSize(760, rows * 130 + 100);
        map.setMinHeight(rows * 130 + 100);

        Map<String, double[]> positions = new LinkedHashMap<>();
        for (int i = 0; i < cities.size(); i++) {
            String city = cities.get(i);
            int column = i % columns;
            int row = i / columns;
            positions.put(cityKey(city), new double[] {110 + column * 250, 70 + row * 130});
        }

        for (Route route : routeService.getAllRoutes()) {
            double[] source = positions.get(cityKey(route.getSource()));
            double[] destination = positions.get(cityKey(route.getDestination()));
            if (source == null || destination == null) {
                continue;
            }
            Line edge = new Line(source[0], source[1], destination[0], destination[1]);
            edge.getStyleClass().add("route-map-edge");
            map.getChildren().add(edge);
            routeLines.put(edgeKey(route.getSource(), route.getDestination()), edge);

            Label distance = new Label(formatNumber(route.getDistance()) + " km");
            distance.getStyleClass().add("route-map-distance");
            distance.setLayoutX((source[0] + destination[0]) / 2 - 28);
            distance.setLayoutY((source[1] + destination[1]) / 2 - 15);
            map.getChildren().add(distance);
        }

        for (String city : cities) {
            double[] position = positions.get(cityKey(city));
            Label node = new Label(city);
            node.setAlignment(Pos.CENTER);
            node.setPrefSize(130, 42);
            node.setMinSize(110, 42);
            node.setLayoutX(position[0] - 65);
            node.setLayoutY(position[1] - 21);
            node.getStyleClass().add("route-map-city");
            map.getChildren().add(node);
            cityNodes.put(cityKey(city), node);
        }
        if (cities.isEmpty()) {
            Label empty = new Label("Add routes to display connected cities.");
            empty.getStyleClass().add("muted");
            empty.setLayoutX(18);
            empty.setLayoutY(24);
            map.getChildren().add(empty);
        }
        return map;
    }

    private String cityKey(String city) {
        return city.toLowerCase(Locale.ROOT);
    }

    private String edgeKey(String firstCity, String secondCity) {
        String first = cityKey(firstCity);
        String second = cityKey(secondCity);
        return first.compareTo(second) < 0
                ? first + "|" + second : second + "|" + first;
    }

    private void searchRoute(TableView<Route> table, TextField input, String method) {
        Integer id = parseId(input.getText(), "route ID");
        if (id == null) {
            return;
        }
        Route found;
        if ("Binary Search".equals(method)) {
            Route[] sorted = routeService.getAllRoutes();
            MergeSort.sortRoutes(sorted);
            found = BinarySearch.search(sorted, id);
        } else {
            found = routeService.findRoute(id);
        }
        showSearchResult(table, found, "Route");
    }

    private void addRoute() {
        Map<String, String> values = showForm("Add route",
                new FieldSpec("Route ID", "id", "", 1),
                new FieldSpec("Source city", "source", "", null),
                new FieldSpec("Destination city", "destination", "", null),
                new FieldSpec("Distance (km)", "distance", "", 0.01),
                new FieldSpec("Travel time (hours)", "time", "", 0.01),
                new FieldSpec("Fare (Rs.)", "fare", "", 0));
        if (values == null) {
            return;
        }
        Route route = new Route(Integer.parseInt(values.get("id")), values.get("source"),
                values.get("destination"), Double.parseDouble(values.get("distance")),
                Double.parseDouble(values.get("time")), Double.parseDouble(values.get("fare")));
        if (routeService.addRoute(route)) {
            notifyUser("Route " + route.getSource() + " – " + route.getDestination() + " added.", false);
            refreshCurrentView();
        } else {
            notifyUser("Could not add route. Check the ID, city pair, distance, and route capacity.", true);
        }
    }

    private void runBfs(Bus bus, String startCity, String destinationCity,
                        Map<String, Label> cityNodes, Map<String, Line> routeLines,
                        HBox nodes, Label caption) {
        nodes.getChildren().clear();
        for (Label cityNode : cityNodes.values()) {
            cityNode.getStyleClass().removeAll(
                    "route-map-city-visited", "route-map-city-path");
        }
        for (Line routeLine : routeLines.values()) {
            routeLine.getStyleClass().remove("route-map-edge-path");
        }

        if (bus == null) {
            caption.setText("Select a bus to trace its route.");
            return;
        }
        if (startCity == null || startCity.trim().isEmpty()
                || destinationCity == null || destinationCity.trim().isEmpty()) {
            caption.setText("Enter an origin and destination for the selected bus.");
            notifyUser("Enter both cities to trace the selected bus route.", true);
            return;
        }

        String start = startCity.trim();
        String destination = destinationCity.trim();
        String traversal = routeService.getGraph().BFS(start);
        Journey journey = routeService.findJourneyOnItinerary(
                bus.getRouteStops(), start, destination);
        if ("Starting city not found!".equals(traversal)) {
            caption.setText("Starting city \"" + start + "\" is not in the route graph.");
            notifyUser("Starting city not found in the route graph.", true);
            return;
        }
        if (journey == null) {
            caption.setText(bus.getBusNumber() + " does not serve "
                    + start + " → " + destination + " in that stop order.");
            notifyUser("Selected bus does not serve that journey in order.", true);
            return;
        }

        List<String> path = journey.getStops();
        String[] visitedCities = traversal.split(" -> ");
        List<Label> chips = new ArrayList<>();
        for (String city : visitedCities) {
            Label chip = new Label(city);
            chip.getStyleClass().add("bfs-node");
            chips.add(chip);
            nodes.getChildren().add(chip);
        }
        caption.setText("Bus " + bus.getBusNumber() + " · "
                + String.join(" → ", path) + "  ·  "
                + formatNumber(journey.getDistance()) + " km"
                + "  ·  " + formatNumber(journey.getTravelTime()) + " hours"
                + "  ·  BFS visits " + visitedCities.length + " cities");

        Timeline timeline = new Timeline();
        for (int i = 0; i < visitedCities.length; i++) {
            final int index = i;
            Label mapNode = cityNodes.get(cityKey(visitedCities[i]));
            timeline.getKeyFrames().add(new KeyFrame(Duration.millis(i * 240L), event -> {
                chips.get(index).getStyleClass().add("bfs-node-visited");
                pulse(chips.get(index));
                if (mapNode != null) {
                    mapNode.getStyleClass().add("route-map-city-visited");
                    pulse(mapNode);
                }
            }));
        }
        long pathStart = visitedCities.length * 240L + 220L;
        for (int i = 0; i < path.size(); i++) {
            final int index = i;
            Label mapNode = cityNodes.get(cityKey(path.get(i)));
            timeline.getKeyFrames().add(new KeyFrame(
                    Duration.millis(pathStart + i * 320L), event -> {
                        if (mapNode != null) {
                            mapNode.getStyleClass().add("route-map-city-path");
                            pulse(mapNode);
                        }
                        if (index > 0) {
                            Line edge = routeLines.get(edgeKey(path.get(index - 1), path.get(index)));
                            if (edge != null) {
                                edge.getStyleClass().add("route-map-edge-path");
                            }
                        }
                    }));
        }
        timeline.play();
    }

    private Node buildTicketView() {
        ComboBox<Passenger> passengerChoice = new ComboBox<>();
        passengerChoice.setItems(FXCollections.observableArrayList(passengerService.getAllPassengers()));
        passengerChoice.setConverter(new StringConverter<Passenger>() {
            @Override
            public String toString(Passenger passenger) {
                return passenger == null ? "" : passenger.getName() + "  ·  #" + passenger.getPassengerId();
            }
            @Override
            public Passenger fromString(String value) {
                return null;
            }
        });
        passengerChoice.setPromptText("Select passenger");
        passengerChoice.setMaxWidth(Double.MAX_VALUE);
        if (passengerChoice.getItems().size() > 0) {
            passengerChoice.getSelectionModel().selectFirst();
        }

        ComboBox<Bus> busChoice = new ComboBox<>();
        busChoice.setItems(FXCollections.observableArrayList(busService.getAllBuses()));
        busChoice.setConverter(new StringConverter<Bus>() {
            @Override
            public String toString(Bus bus) {
                return bus == null ? "" : bus.getBusNumber() + "  ·  " + bus.getAvailableSeats()
                        + " seats available  ·  " + String.join(" → ", bus.getRouteStops());
            }
            @Override
            public Bus fromString(String value) {
                return null;
            }
        });
        busChoice.setPromptText("Select bus");
        busChoice.setMaxWidth(Double.MAX_VALUE);

        List<String> cities = getRouteCities();
        ComboBox<String> originChoice = new ComboBox<>(FXCollections.observableArrayList(cities));
        ComboBox<String> destinationChoice = new ComboBox<>(FXCollections.observableArrayList(cities));
        originChoice.setPromptText("Origin");
        destinationChoice.setPromptText("Destination");
        originChoice.setMaxWidth(Double.MAX_VALUE);
        destinationChoice.setMaxWidth(Double.MAX_VALUE);
        if (busChoice.getItems().size() > 0) {
            Bus firstBus = busChoice.getItems().get(0);
            busChoice.getSelectionModel().selectFirst();
            if (firstBus.getRouteStops().size() >= 2) {
                originChoice.setValue(firstBus.getRouteStops().get(0));
                destinationChoice.setValue(
                        firstBus.getRouteStops().get(firstBus.getRouteStops().size() - 1));
            }
        }

        Label availability = new Label("Choose a bus to check seat availability.");
        availability.getStyleClass().add("booking-info");
        Label fare = new Label("Journey fare: —");
        fare.getStyleClass().add("booking-fare");
        Label journeyStops = new Label("Select valid journey endpoints.");
        journeyStops.getStyleClass().add("muted");
        journeyStops.setWrapText(true);
        Label seatSelection = new Label("Choose a bus to view seats.");
        seatSelection.getStyleClass().add("seat-selection");
        GridPane seatGrid = new GridPane();
        seatGrid.setHgap(7);
        seatGrid.setVgap(10);
        seatGrid.setAlignment(Pos.CENTER);
        seatGrid.getStyleClass().add("seat-grid");
        int[] selectedSeat = {0};
        Map<Integer, Button> seatButtons = new LinkedHashMap<>();
        Runnable[] detailsRefresh = {() -> { }};

        HBox legend = new HBox(12,
                seatLegend("Free", "seat-free"),
                seatLegend("Booked", "seat-booked"),
                seatLegend("Selected", "seat-selected"));
        legend.setAlignment(Pos.CENTER_LEFT);
        Label steeringWheel = new Label("◉");
        steeringWheel.getStyleClass().add("driver-wheel");
        VBox driverArea = new VBox(8, new Label("DRIVER"), steeringWheel);
        driverArea.setAlignment(Pos.CENTER);
        driverArea.getStyleClass().add("bus-front");
        HBox busInterior = new HBox(16, driverArea, seatGrid);
        busInterior.setAlignment(Pos.CENTER_LEFT);
        busInterior.getStyleClass().add("bus-interior");
        ScrollPane seatScroll = new ScrollPane(busInterior);
        seatScroll.setFitToWidth(true);
        seatScroll.setFitToHeight(true);
        seatScroll.setPrefViewportHeight(190);
        seatScroll.getStyleClass().add("seat-scroll");

        Button book = SmartBusViewBuilder.button("Book selected seat", "button-primary");
        Runnable renderSeats = () -> renderSeatMap(
                busChoice.getValue(), seatGrid, seatSelection, selectedSeat, seatButtons,
                () -> detailsRefresh[0].run());
        Runnable updateJourneyDetails = () -> {
            Bus bus = busChoice.getValue();
            String origin = originChoice.getValue();
            String destination = destinationChoice.getValue();
            Journey journey = bus == null || origin == null || destination == null
                    ? null : routeService.findJourneyOnItinerary(
                    bus.getRouteStops(), origin, destination);
            if (journey == null) {
                journeyStops.setText("This bus does not serve the selected journey in that order.");
                fare.setText("Journey fare: —");
                availability.setText(bus == null
                        ? "Choose a bus to check seat availability."
                        : "Choose endpoints included in this bus's ordered stops.");
                availability.getStyleClass().setAll("booking-info");
                book.setDisable(true);
                return;
            }

            journeyStops.setText(String.join("  →  ", journey.getStops())
                    + "   ·   " + formatNumber(journey.getDistance()) + " km"
                    + "   ·   " + formatNumber(journey.getTravelTime()) + " hours");
            fare.setText("Journey fare: Rs. " + formatNumber(journey.getFare()));
            if (bus.getAvailableSeats() == 0) {
                availability.setText("BUS FULL  ·  Booking will join the waiting list");
                availability.getStyleClass().setAll("booking-info", "booking-waiting");
                seatSelection.setText("No seats available. You can still join the waiting list.");
                book.setText("Join waiting list");
                book.setDisable(false);
            } else {
                availability.setText(bus.getAvailableSeats() + " seats free  ·  "
                        + bus.getBookedSeats() + " booked on this itinerary");
                availability.getStyleClass().setAll("booking-info", "booking-available");
                seatSelection.setText(selectedSeat[0] == 0
                        ? "Select a green seat to continue."
                        : "Seat " + selectedSeat[0] + " selected");
                book.setText("Book selected seat");
                book.setDisable(selectedSeat[0] == 0);
            }
        };
        detailsRefresh[0] = updateJourneyDetails;
        busChoice.valueProperty().addListener((observable, oldBus, bus) -> {
            selectedSeat[0] = 0;
            renderSeats.run();
            if (bus != null && !bus.getRouteStops().isEmpty()) {
                originChoice.setValue(bus.getRouteStops().get(0));
                destinationChoice.setValue(bus.getRouteStops().get(
                        bus.getRouteStops().size() - 1));
            }
            updateJourneyDetails.run();
        });
        originChoice.valueProperty().addListener((observable, oldCity, city) ->
                updateJourneyDetails.run());
        destinationChoice.valueProperty().addListener((observable, oldCity, city) ->
                updateJourneyDetails.run());
        renderSeats.run();
        updateJourneyDetails.run();

        book.setOnAction(event -> {
            Passenger passenger = passengerChoice.getValue();
            Bus bus = busChoice.getValue();
            String origin = originChoice.getValue();
            String destination = destinationChoice.getValue();
            if (passenger == null || bus == null || origin == null || destination == null) {
                notifyUser("Select a passenger, bus, origin, and destination.", true);
                return;
            }
            if (ticketService.hasActiveTicket(passenger.getPassengerId())) {
                notifyUser("This passenger already has an active ticket. Cancel it before booking again.",
                        true);
                return;
            }
            if (bus.getAvailableSeats() > 0 && selectedSeat[0] == 0) {
                notifyUser("Select a green seat before booking.", true);
                return;
            }
            Ticket ticket = ticketService.bookJourney(passenger.getPassengerId(),
                    bus.getBusId(), origin, destination, selectedSeat[0]);
            if (ticket == null) {
                notifyUser("Journey or seat is no longer available. Review the bus stops and seat map.", true);
                return;
            }
            notifyUser("Ticket #" + ticket.getTicketId()
                    + ("WAITING".equals(ticket.getStatus())
                    ? " added to the waiting list." : " confirmed for seat " + ticket.getSeatNumber() + "."),
                    "WAITING".equals(ticket.getStatus()));
            refreshCurrentView();
        });

        GridPane bookingFields = new GridPane();
        bookingFields.setHgap(14);
        bookingFields.setVgap(9);
        addBookingField(bookingFields, 0, "Passenger", passengerChoice);
        addBookingField(bookingFields, 1, "Bus", busChoice);
        addBookingField(bookingFields, 2, "Origin", originChoice);
        addBookingField(bookingFields, 3, "Destination", destinationChoice);
        VBox bookingCard = SmartBusViewBuilder.card(
                new VBox(4, new Label("New reservation"),
                        new Label("Pick a stop-to-stop journey on the selected bus.")),
                bookingFields, journeyStops, fare, availability, book);
        bookingCard.getStyleClass().add("booking-card");
        bookingCard.setPrefWidth(350);
        VBox.setVgrow(bookingFields, Priority.ALWAYS);

        VBox seatCard = SmartBusViewBuilder.card(
                new Label("Select a seat"),
                seatScroll,
                legend,
                seatSelection);
        seatCard.getStyleClass().add("seat-map-card");
        seatCard.setMinWidth(490);
        HBox.setHgrow(seatCard, Priority.ALWAYS);

        TableView<Ticket> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.getColumns().add(column("Ticket ID", "ticketId", 80));
        table.getColumns().add(objectColumn("Passenger", ticket -> ticket.getPassenger().getName(), 130));
        table.getColumns().add(objectColumn("Bus", ticket -> ticket.getBus().getBusNumber(), 95));
        table.getColumns().add(objectColumn("Journey", ticket ->
                String.join(" → ", ticket.getJourney().getStops()), 190));
        table.getColumns().add(column("Seat", "seatNumber", 60));
        table.getColumns().add(objectColumn("Fare",
                ticket -> "Rs. " + formatNumber(ticket.getFare()), 85));
        TableColumn<Ticket, String> status = new TableColumn<>("Status");
        status.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getStatus()));
        status.setCellFactory(column -> new TableCell<Ticket, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                    setText(null);
                    return;
                }
                Label badge = new Label(item);
                badge.getStyleClass().addAll("status-pill", "status-" + item.toLowerCase());
                setGraphic(badge);
                setText(null);
            }
        });
        status.setPrefWidth(115);
        table.getColumns().add(status);
        table.setItems(FXCollections.observableArrayList(ticketService.getAllTickets()));
        table.setPlaceholder(new Label("No tickets booked yet."));

        TextField ticketSearch = searchField("Ticket ID");
        Button find = SmartBusViewBuilder.button("Search", "button-secondary");
        Button clear = SmartBusViewBuilder.button("Clear", "button-quiet");
        Button cancel = SmartBusViewBuilder.button("Cancel selected", "button-danger");
        find.setOnAction(event -> {
            Integer id = parseId(ticketSearch.getText(), "ticket ID");
            if (id != null) {
                showSearchResult(table, ticketService.searchTicket(id), "Ticket");
            }
        });
        clear.setOnAction(event -> {
            ticketSearch.clear();
            table.setItems(FXCollections.observableArrayList(ticketService.getAllTickets()));
        });
        cancel.setOnAction(event -> cancelTicket(table.getSelectionModel().getSelectedItem()));
        HBox ticketTools = SmartBusViewBuilder.toolbar(ticketSearch, find, clear, spacer(), cancel);
        SmartBusViewBuilder.grow(ticketSearch);
        VBox ticketCard = SmartBusViewBuilder.card(
                new Label("All tickets"), ticketTools, table);
        VBox.setVgrow(table, Priority.ALWAYS);
        HBox reservationRow = new HBox(16, bookingCard, seatCard);
        VBox layout = new VBox(16, reservationRow, ticketCard);
        VBox.setVgrow(ticketCard, Priority.ALWAYS);
        return SmartBusViewBuilder.page("Ticket management",
                "Create reservations, review ticket status, and manage cancellations.", layout);
    }

    private List<String> getRouteCities() {
        List<String> cities = new ArrayList<>();
        for (Route route : routeService.getAllRoutes()) {
            addCity(cities, route.getSource());
            addCity(cities, route.getDestination());
        }
        return cities;
    }

    private void addCity(List<String> cities, String candidate) {
        for (String city : cities) {
            if (city.equalsIgnoreCase(candidate)) {
                return;
            }
        }
        cities.add(candidate);
    }

    private List<String> parseStops(String input) {
        List<String> stops = new ArrayList<>();
        for (String stop : input.split(",", -1)) {
            if (!stop.trim().isEmpty()) {
                stops.add(stop.trim());
            }
        }
        return stops;
    }

    private boolean isValidBusItinerary(List<String> stops) {
        if (stops == null || stops.size() < 2) {
            return false;
        }
        for (int i = 0; i < stops.size(); i++) {
            for (int j = i + 1; j < stops.size(); j++) {
                if (stops.get(i).equalsIgnoreCase(stops.get(j))) {
                    return false;
                }
            }
        }
        Journey journey = routeService.findJourneyOnItinerary(
                stops, stops.get(0), stops.get(stops.size() - 1));
        return journey != null && journey.getStops().size() == stops.size();
    }

    private void renderSeatMap(Bus bus, GridPane grid, Label selection,
                               int[] selectedSeat, Map<Integer, Button> buttons,
                               Runnable onSelectionChanged) {
        grid.getChildren().clear();
        buttons.clear();
        if (bus == null) {
            selection.setText("Choose a bus to view seats.");
            return;
        }

        boolean[] bookedSeats = ticketService.getBookedSeats(bus.getBusId());
        for (int seatNumber = 1; seatNumber <= bus.getTotalSeats(); seatNumber++) {
            final int seat = seatNumber;
            Button seatButton = new Button(String.valueOf(seatNumber));
            seatButton.getStyleClass().add("seat-button");
            if (seatNumber < bookedSeats.length && bookedSeats[seatNumber]) {
                seatButton.getStyleClass().add("seat-booked");
                seatButton.setDisable(true);
            } else {
                seatButton.getStyleClass().add(
                        selectedSeat[0] == seatNumber ? "seat-selected" : "seat-free");
                seatButton.setOnAction(event -> {
                    selectedSeat[0] = seat;
                    renderSeatMap(bus, grid, selection, selectedSeat, buttons,
                            onSelectionChanged);
                    onSelectionChanged.run();
                });
                enableHoverScale(seatButton, 1.08);
            }
            buttons.put(seatNumber, seatButton);
            int positionAcross = (seatNumber - 1) % 4;
            int row = positionAcross < 2 ? positionAcross : positionAcross + 1;
            int column = ((seatNumber - 1) / 4) + 1;
            grid.add(seatButton, column, row);
        }

        if (bus.getAvailableSeats() == 0) {
            selection.setText("No seats free on this bus.");
        } else {
            selection.setText(selectedSeat[0] == 0
                    ? "Choose a green seat."
                    : "Seat " + selectedSeat[0] + " selected.");
        }
    }

    private HBox seatLegend(String label, String styleClass) {
        Label swatch = new Label();
        swatch.getStyleClass().addAll("seat-legend-swatch", styleClass);
        Label text = new Label(label);
        text.getStyleClass().add("muted");
        HBox legend = new HBox(6, swatch, text);
        legend.setAlignment(Pos.CENTER_LEFT);
        return legend;
    }

    private void cancelTicket(Ticket ticket) {
        if (ticket == null) {
            notifyUser("Select a ticket to cancel.", true);
            return;
        }
        if ("CANCELLED".equals(ticket.getStatus())) {
            notifyUser("This ticket is already cancelled.", true);
            return;
        }
        String message = "Cancel ticket #" + ticket.getTicketId() + " for "
                + ticket.getPassenger().getName() + "?";
        if (!confirm(message, "If a confirmed seat is released, the next eligible waiting passenger will be promoted.")) {
            return;
        }
        boolean wasConfirmed = "CONFIRMED".equals(ticket.getStatus());
        int waitingBefore = ticketService.getWaitingQueue().size();
        ticketService.cancelTicket(ticket.getTicketId());
        boolean promoted = wasConfirmed && waitingBefore > ticketService.getWaitingQueue().size();
        notifyUser(promoted ? "Ticket cancelled. A waiting passenger was promoted."
                : "Ticket #" + ticket.getTicketId() + " cancelled.", promoted);
        refreshCurrentView();
    }

    private Node buildWaitingView() {
        Queue<Ticket> queue = ticketService.getWaitingQueue();
        List<Ticket> waiting = queue.toList();
        HBox summary = new HBox(12,
                metric("People waiting", String.valueOf(waiting.size())),
                metric("Queue order", "FIFO · Front → Rear"));
        summary.getStyleClass().add("queue-summary");

        HBox queueCards = new HBox(14);
        queueCards.setAlignment(Pos.TOP_LEFT);
        if (waiting.isEmpty()) {
            VBox empty = SmartBusViewBuilder.card(
                    new Label("The waiting list is clear"),
                    new Label("When a bus is full, new bookings will appear here in FIFO order."));
            empty.getStyleClass().add("empty-queue");
            queueCards.getChildren().add(empty);
        } else {
            for (int i = 0; i < waiting.size(); i++) {
                Ticket ticket = waiting.get(i);
                VBox item = SmartBusViewBuilder.card(
                        new Label(String.format("%02d", i + 1)),
                        new Label("Ticket #" + ticket.getTicketId()),
                        new Label(ticket.getPassenger().getName()),
                        new Label(ticket.getBus().getBusNumber()),
                        new Label(ticket.getRoute().getSource() + " → " + ticket.getRoute().getDestination()));
                item.getStyleClass().add("queue-card");
                queueCards.getChildren().add(item);
                if (i < waiting.size() - 1) {
                    Label arrow = new Label("→");
                    arrow.getStyleClass().add("queue-arrow");
                    queueCards.getChildren().add(arrow);
                }
            }
        }

        VBox queueCard = SmartBusViewBuilder.card(
                new HBox(new Label("Front of queue"), spacer(), new Label("Rear of queue")),
                queueCards);
        return SmartBusViewBuilder.page("Waiting list",
                "Live view of the ticketService FIFO queue. Confirmed cancellations promote eligible passengers.",
                summary, queueCard);
    }

    private void addBookingField(GridPane grid, int row, String label, Node input) {
        Label fieldLabel = new Label(label);
        fieldLabel.getStyleClass().add("field-label");
        grid.add(fieldLabel, 0, row * 2);
        grid.add(input, 0, row * 2 + 1);
    }

    private <T> TableColumn<T, ?> column(String title, String property, double width) {
        TableColumn<T, Object> column = new TableColumn<>(title);
        column.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>(property));
        column.setPrefWidth(width);
        return column;
    }

    private TableColumn<Route, String> numberColumn(String title, String property,
                                                     double width, String prefixOrSuffix) {
        TableColumn<Route, String> column = new TableColumn<>(title);
        column.setCellValueFactory(cell -> {
            double value;
            switch (property) {
                case "distance": value = cell.getValue().getDistance(); break;
                case "travelTime": value = cell.getValue().getTravelTime(); break;
                default: value = cell.getValue().getFare(); break;
            }
            String formatted = formatNumber(value);
            String text = "fare".equals(property) ? prefixOrSuffix + formatted : formatted + prefixOrSuffix;
            return new javafx.beans.property.SimpleStringProperty(text);
        });
        column.setPrefWidth(width);
        return column;
    }

    private TableColumn<Ticket, String> objectColumn(String title,
                                                      Function<Ticket, String> value,
                                                      double width) {
        TableColumn<Ticket, String> column = new TableColumn<>(title);
        column.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(value.apply(cell.getValue())));
        column.setPrefWidth(width);
        return column;
    }

    private void showSearchResult(TableView<?> table, Object result, String type) {
        if (result == null) {
            notifyUser(type + " not found.", true);
            return;
        }
        table.getSelectionModel().clearSelection();
        int index = table.getItems().indexOf(result);
        if (index >= 0) {
            table.getSelectionModel().select(index);
            table.scrollTo(index);
        }
        notifyUser(type + " found.", false);
    }

    private Map<String, String> showForm(String title, FieldSpec... specs) {
        Dialog<Map<String, String>> dialog = new Dialog<>();
        dialog.setTitle(title);
        dialog.setHeaderText(null);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        dialog.getDialogPane().getStyleClass().add("form-dialog");
        GridPane grid = new GridPane();
        grid.setHgap(14);
        grid.setVgap(13);
        grid.setPadding(new Insets(20, 10, 12, 10));
        ColumnConstraints labelColumn = new ColumnConstraints();
        labelColumn.setMinWidth(130);
        ColumnConstraints inputColumn = new ColumnConstraints();
        inputColumn.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(labelColumn, inputColumn);

        Map<String, TextField> inputs = new LinkedHashMap<>();
        for (int i = 0; i < specs.length; i++) {
            FieldSpec spec = specs[i];
            Label label = new Label(spec.label);
            label.getStyleClass().add("field-label");
            TextField input = new TextField(spec.initial);
            input.setPromptText(spec.numeric ? "Enter a number" : spec.label);
            inputs.put(spec.key, input);
            grid.add(label, 0, i);
            grid.add(input, 1, i);
        }
        dialog.getDialogPane().setContent(grid);
        Node okButton = dialog.getDialogPane().lookupButton(ButtonType.OK);
        okButton.addEventFilter(javafx.event.ActionEvent.ACTION, event -> {
            for (FieldSpec spec : specs) {
                String value = inputs.get(spec.key).getText().trim();
                if (value.isEmpty()) {
                    showAlert(Alert.AlertType.WARNING, "Missing information",
                            spec.label + " is required.");
                    event.consume();
                    return;
                }
                if (spec.numeric) {
                    try {
                        double numeric = Double.parseDouble(value);
                        if (!Double.isFinite(numeric) || numeric < spec.minimum) {
                            throw new NumberFormatException();
                        }
                        if (spec.integer && numeric != Math.rint(numeric)) {
                            throw new NumberFormatException();
                        }
                    } catch (NumberFormatException exception) {
                        showAlert(Alert.AlertType.WARNING, "Invalid " + spec.label,
                                "Enter a valid number" + (spec.minimum == null
                                        ? "." : " no smaller than " + spec.minimum + "."));
                        event.consume();
                        return;
                    }
                }
            }
        });
        dialog.setResultConverter(button -> {
            if (button != ButtonType.OK) {
                return null;
            }
            Map<String, String> result = new LinkedHashMap<>();
            inputs.forEach((key, input) -> result.put(key, input.getText().trim()));
            return result;
        });
        return dialog.showAndWait().orElse(null);
    }

    private Integer parseId(String input, String label) {
        try {
            int id = Integer.parseInt(input.trim());
            if (id <= 0) {
                throw new NumberFormatException();
            }
            return id;
        } catch (NumberFormatException exception) {
            notifyUser("Enter a valid positive " + label + ".", true);
            return null;
        }
    }

    private boolean confirm(String title, String details) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm action");
        alert.setHeaderText(title);
        alert.setContentText(details);
        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void notifyUser(String message, boolean error) {
        Label toast = new Label(message);
        toast.getStyleClass().addAll("toast", error ? "toast-error" : "toast-success");
        toast.setMaxWidth(420);
        toast.setWrapText(true);
        toast.setOpacity(0);
        toast.setTranslateY(12);
        toastHost.getChildren().add(toast);
        FadeTransition in = new FadeTransition(Duration.millis(180), toast);
        in.setToValue(1);
        TranslateTransition slideIn = new TranslateTransition(Duration.millis(180), toast);
        slideIn.setToY(0);
        new ParallelTransition(in, slideIn).play();
        Timeline dismiss = new Timeline(new KeyFrame(Duration.seconds(3.2), event -> {
            FadeTransition out = new FadeTransition(Duration.millis(180), toast);
            out.setToValue(0);
            out.setOnFinished(done -> toastHost.getChildren().remove(toast));
            out.play();
        }));
        dismiss.play();
    }

    private void refreshCurrentView() {
        showView(activeView);
    }

    private VBox metric(String title, String value) {
        Label heading = new Label(title);
        heading.getStyleClass().add("metric-heading");
        Label amount = new Label(value);
        amount.getStyleClass().add("metric-value");
        VBox metric = new VBox(4, heading, amount);
        metric.getStyleClass().add("metric");
        return metric;
    }

    private VBox headingGroup(Node title, Node subtitle) {
        VBox group = new VBox(4, title, subtitle);
        return group;
    }

    private Node spacer() {
        RegionSpacer spacer = new RegionSpacer();
        return spacer;
    }

    private TextField searchField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.getStyleClass().add("search-field");
        return field;
    }

    private Label smallTag(String text) {
        Label tag = new Label(text);
        tag.getStyleClass().add("small-tag");
        return tag;
    }

    private String formatNumber(double value) {
        return value == Math.rint(value) ? String.format("%.0f", value) : String.format("%.1f", value);
    }

    private void enableHoverScale(Node node, double scale) {
        node.setOnMouseEntered(event -> {
            ScaleTransition transition = new ScaleTransition(Duration.millis(130), node);
            transition.setToX(scale);
            transition.setToY(scale);
            transition.play();
        });
        node.setOnMouseExited(event -> {
            ScaleTransition transition = new ScaleTransition(Duration.millis(130), node);
            transition.setToX(1);
            transition.setToY(1);
            transition.play();
        });
    }

    private void pulse(Node node) {
        node.setScaleX(0.92);
        node.setScaleY(0.92);
        ScaleTransition transition = new ScaleTransition(Duration.millis(170), node);
        transition.setToX(1);
        transition.setToY(1);
        transition.play();
    }

    private static final class FieldSpec {
        private final String label;
        private final String key;
        private final String initial;
        private final Double minimum;
        private final boolean numeric;
        private final boolean integer;

        private FieldSpec(String label, String key, String initial, Number minimum) {
            this.label = label;
            this.key = key;
            this.initial = initial;
            this.numeric = minimum != null;
            this.minimum = minimum == null ? null : minimum.doubleValue();
            this.integer = "id".equals(key) || "seats".equals(key);
        }
    }

    private static final class RegionSpacer extends javafx.scene.layout.Region {
        private RegionSpacer() {
            HBox.setHgrow(this, Priority.ALWAYS);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
