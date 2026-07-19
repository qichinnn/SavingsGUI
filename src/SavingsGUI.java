import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SavingsGUI extends Application {

    SavingsAccount account = new SavingsAccount("S1001", "Jing", 500.00);

    @Override
    public void start(Stage stage) {

        Label title = new Label("Savings Account System");

        Label idLabel = new Label("Account ID : " + account.getAccountID());
        Label nameLabel = new Label("Account Name : " + account.getAccountName());
        Label balanceLabel = new Label("Current Balance : " + account.viewBalance());

        Label amountLabel = new Label("Enter Amount:");

        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount");

        Button depositBtn = new Button("Deposit");
        Button withdrawBtn = new Button("Withdraw");
        Button viewBtn = new Button("View Balance");

        TextArea messageArea = new TextArea();
        messageArea.setEditable(false);
        messageArea.setPrefRowCount(5);

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(depositBtn, withdrawBtn, viewBtn);

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(
                title,
                idLabel,
                nameLabel,
                balanceLabel,
                amountLabel,
                amountField,
                buttonBox,
                messageArea
        );

        depositBtn.setOnAction(e -> {
            try {
                String input = amountField.getText();

                if (input.isEmpty()) {
                    messageArea.setText("Please enter an amount.");
                    return;
                }

                double amount = Double.parseDouble(input);
                String result = account.deposit(amount);

                messageArea.setText(result);
                balanceLabel.setText("Current Balance : " + account.viewBalance());

                amountField.clear();

            } catch (NumberFormatException ex) {
                messageArea.setText("Invalid input. Please enter numbers only.");
            }
        });

        withdrawBtn.setOnAction(e -> {
            try {
                String input = amountField.getText();

                if (input.isEmpty()) {
                    messageArea.setText("Please enter an amount.");
                    return;
                }

                double amount = Double.parseDouble(input);
                String result = account.withdraw(amount);

                messageArea.setText(result);
                balanceLabel.setText("Current Balance : " + account.viewBalance());

                amountField.clear();

            } catch (NumberFormatException ex) {
                messageArea.setText("Invalid input. Please enter numbers only.");
            }
        });

        viewBtn.setOnAction(e -> {
            messageArea.setText("Current Balance : " + account.viewBalance());
        });

        Scene scene = new Scene(root, 420, 420);

        stage.setTitle("Savings Account");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

class Account {

    private final String accountID;
    private final String accountName;
    private double balance;

    public Account(String accountID, String accountName, double balance) {

        if (accountID == null || accountID.isEmpty()) {
            throw new IllegalArgumentException("Account ID cannot be empty.");
        }

        if (accountName == null || accountName.isEmpty()) {
            throw new IllegalArgumentException("Account Name cannot be empty.");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }

        this.accountID = accountID;
        this.accountName = accountName;
        this.balance = balance;
    }

    public String getAccountID() {
        return accountID;
    }

    public String getAccountName() {
        return accountName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String viewBalance() {
        return String.format("RM %.2f", balance);
    }
}

class SavingsAccount extends Account {

    public SavingsAccount(String accountID, String accountName, double balance) {
        super(accountID, accountName, balance);
    }

    public String deposit(double amount) {

        if (amount <= 0) {
            return "Amount must be greater than RM0.";
        }

        if (amount > 1000) {
            return "Maximum deposit is RM1000.";
        }

        super.setBalance(super.getBalance() + amount);

        return "Deposit Successful!";
    }

    public String withdraw(double amount) {

        if (amount <= 0) {
            return "Amount must be greater than RM0.";
        }

        if (amount > super.getBalance()) {
            return "Insufficient Balance.";
        }

        super.setBalance(super.getBalance() - amount);

        return "Withdrawal Successful!";
    }
}