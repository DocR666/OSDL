import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class App extends Application {

    // Data storage
    private ObservableList<Room> roomList = FXCollections.observableArrayList();
    private ObservableList<Customer> customerList = FXCollections.observableArrayList();

    // TableViews
    private TableView<Room> roomTable = new TableView<>();
    private TableView<Customer> customerTable = new TableView<>();

    @Override
    public void start(Stage primaryStage) {
        TabPane tabPane = new TabPane();

        Tab roomTab = new Tab("Room Management", createRoomManagementPane());
        Tab customerTab = new Tab("Customer Management", createCustomerManagementPane());
        Tab bookingTab = new Tab("Booking & Checkout", createBookingPane());

        tabPane.getTabs().addAll(roomTab, customerTab, bookingTab);
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Scene scene = new Scene(tabPane, 800, 600);
        primaryStage.setTitle("Hotel Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Room Management
    private VBox createRoomManagementPane() {
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(10));

        TextField roomNumberField = new TextField();
        ComboBox<String> roomTypeBox = new ComboBox<>();
        roomTypeBox.getItems().addAll("Single", "Double", "Deluxe");
        TextField priceField = new TextField();
        Button addRoomButton = new Button("Add Room");

        form.add(new Label("Room Number:"), 0, 0);
        form.add(roomNumberField, 1, 0);
        form.add(new Label("Room Type:"), 0, 1);
        form.add(roomTypeBox, 1, 1);
        form.add(new Label("Price per Day:"), 0, 2);
        form.add(priceField, 1, 2);
        form.add(addRoomButton, 1, 3);

        // Room Table
        roomTable.setItems(roomList);
        roomTable.getColumns().addAll(
                createColumn("Room Number", "roomNumber", 100),
                createColumn("Room Type", "roomType", 150),
                createColumn("Price per Day", "pricePerDay", 120),
                createColumn("Available", "available", 100)
        );

        addRoomButton.setOnAction(e -> {
            try {
                int roomNumber = Integer.parseInt(roomNumberField.getText());
                String roomType = roomTypeBox.getValue();
                double price = Double.parseDouble(priceField.getText());

                Room room = new Room(roomNumber, roomType, price, true);
                roomList.add(room);

                showAlert(Alert.AlertType.INFORMATION, "Room added successfully!");
                roomNumberField.clear();
                roomTypeBox.getSelectionModel().clearSelection();
                priceField.clear();
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Invalid input. Please check values.");
            }
        });

        VBox layout = new VBox(10, form, roomTable);
        layout.setPadding(new Insets(10));
        return layout;
    }

    // Customer Management
    private VBox createCustomerManagementPane() {
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(10));

        TextField nameField = new TextField();
        TextField contactField = new TextField();
        TextField roomField = new TextField();
        Button addCustomerButton = new Button("Add Customer");

        form.add(new Label("Name:"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(new Label("Contact:"), 0, 1);
        form.add(contactField, 1, 1);
        form.add(new Label("Room Number:"), 0, 2);
        form.add(roomField, 1, 2);
        form.add(addCustomerButton, 1, 3);

        customerTable.setItems(customerList);
        customerTable.getColumns().addAll(
                createColumn("Name", "name", 150),
                createColumn("Contact", "contactNumber", 150),
                createColumn("Room Number", "bookedRoomNumber", 120)
        );

        addCustomerButton.setOnAction(e -> {
            try {
                String name = nameField.getText();
                String contact = contactField.getText();
                int roomNumber = Integer.parseInt(roomField.getText());

                Room room = findRoom(roomNumber);
                if (room != null && room.isAvailable()) {
                    Customer customer = new Customer(name, contact, roomNumber);
                    customerList.add(customer);
                    room.setAvailable(false);

                    showAlert(Alert.AlertType.INFORMATION, "Customer added and room booked!");
                    nameField.clear();
                    contactField.clear();
                    roomField.clear();
                } else {
                    showAlert(Alert.AlertType.ERROR, "Room not available!");
                }
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Invalid input.");
            }
        });

        VBox layout = new VBox(10, form, customerTable);
        layout.setPadding(new Insets(10));
        return layout;
    }

    // Booking & Checkout
    private VBox createBookingPane() {
        TextField roomNumberField = new TextField();
        Button bookButton = new Button("Book Room");
        Button checkoutButton = new Button("Checkout");

        HBox buttons = new HBox(10, new Label("Room Number:"), roomNumberField, bookButton, checkoutButton);
        buttons.setPadding(new Insets(10));

        bookButton.setOnAction(e -> {
            try {
                int roomNumber = Integer.parseInt(roomNumberField.getText());
                Room room = findRoom(roomNumber);
                if (room != null && room.isAvailable()) {
                    room.setAvailable(false);
                    showAlert(Alert.AlertType.INFORMATION, "Room booked successfully!");
                } else {
                    showAlert(Alert.AlertType.ERROR, "Room not available!");
                }
                roomNumberField.clear();
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Invalid input.");
            }
        });

        checkoutButton.setOnAction(e -> {
            try {
                int roomNumber = Integer.parseInt(roomNumberField.getText());
                Room room = findRoom(roomNumber);
                if (room != null && !room.isAvailable()) {
                    room.setAvailable(true);
                    customerList.removeIf(c -> c.getBookedRoomNumber() == roomNumber);
                    showAlert(Alert.AlertType.INFORMATION, "Checkout successful!");
                } else {
                    showAlert(Alert.AlertType.ERROR, "Room is already available!");
                }
                roomNumberField.clear();
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Invalid input.");
            }
        });

        VBox layout = new VBox(10, buttons);
        layout.setPadding(new Insets(10));
        return layout;
    }

    // Utility methods
    private <T> TableColumn<T, ?> createColumn(String title, String property, int width) {
        TableColumn<T, Object> col = new TableColumn<>(title);
        col.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>(property));
        col.setPrefWidth(width);
        return col;
    }

    private Room findRoom(int roomNumber) {
        for (Room r : roomList) {
            if (r.getRoomNumber() == roomNumber) return r;
        }
        return null;
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(type == Alert.AlertType.ERROR ? "Error" : "Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

// Room class
class Room {
    private int roomNumber;
    private String roomType;
    private double pricePerDay;
    private boolean available;

    public Room(int roomNumber, String roomType, double pricePerDay, boolean available) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.available = available;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public double getPricePerDay() { return pricePerDay; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}

// Customer class
class Customer {
    private String name;
    private String contactNumber;
    private int bookedRoomNumber;

    public Customer(String name, String contactNumber, int bookedRoomNumber) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.bookedRoomNumber = bookedRoomNumber;
    }

    public String getName() { return name; }
    public String getContactNumber() { return contactNumber; }
    public int getBookedRoomNumber() { return bookedRoomNumber; }
}
