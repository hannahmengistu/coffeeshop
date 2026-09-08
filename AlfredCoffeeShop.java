import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import java.io.IOException;
import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.net.InetAddress;
import java.net.Socket;
import java.io.ObjectOutputStream;
import java.net.UnknownHostException;


public class AlfredCoffeeShop extends JFrame implements ActionListener {
	private JLabel firstNameLabel, lastNameLabel, phoneNumberLabel, drinkLabel, pastryLabel, coffeeLogoLabel, addOnLabel, commentLabel, takeOutLabel;
	private JTextField firstNameTextField, lastNameTextField, phoneNumberTextField;
	private JPanel nPanel, cPanel, sPanel, ePanel, wPanel, wPanel2;
	private JComboBox drinkBox, pastryBox, addOnBox;
	private ButtonGroup tempGroup, takeOutGroup;
	private JCheckBox warmedCheckBox;
	private JButton orderButton, printReceiptButton, newOrderButton, exportButton;
	private JRadioButton hotRadioButton, icedRadioButton, forHereRadioButton, toGoRadioButton;
	private JTextArea commentTextArea;
	private ImageIcon coffeeLogoIcon;
	private Socket socket;
	private ObjectOutputStream output;
	
	
	public AlfredCoffeeShop() {		
		super("Alfred Coffee Shop");
		firstNameLabel = new JLabel("First Name: ");
		firstNameTextField = new JTextField(10);
		lastNameLabel = new JLabel("Last Name: ");
		lastNameTextField = new JTextField(10);
		phoneNumberLabel = new JLabel("Phone Number: ");
		phoneNumberTextField = new JTextField(10);
		nPanel = new JPanel();
		nPanel.add(firstNameLabel);
		nPanel.add(firstNameTextField);
		nPanel.add(lastNameLabel);
		nPanel.add(lastNameTextField);
		nPanel.add(phoneNumberLabel);
		nPanel.add(phoneNumberTextField);
		add(nPanel, BorderLayout.NORTH);
		
		
		drinkLabel = new JLabel("Please select your drink of choice: ");
		String drinkData [] = {"-Select-", "Americano", "Cafe Latte", "Cappuccino", "Chai Latte", "Espresso", "Macchiato", "Matcha", "No Drink:)"};
		drinkBox = new JComboBox(drinkData);
		
		icedRadioButton = new JRadioButton("Iced");
		hotRadioButton = new JRadioButton("Hot");
		tempGroup = new ButtonGroup();
		tempGroup.add(icedRadioButton);
		tempGroup.add(hotRadioButton);
		
		pastryLabel = new JLabel("How about a pastry?");
		String pastryData [] = {"-Select-", "Banana Bread", "Blueberry Muffin", "Croissant", "Pumpkin Loaf", "Quiche", "Scone", "No, Thanks!"};
		pastryBox = new JComboBox(pastryData);
		warmedCheckBox = new JCheckBox("Warmed");
		
		
		
		addOnLabel = new JLabel("Any Extras?");
		String addOnData [] = {"-Select-", "Cold Foam", "Shot of Espresso", "Syrup", "No extras"};
		addOnBox = new JComboBox(addOnData);
		cPanel = new JPanel();
		cPanel.setLayout (new GridLayout (5, 1));
		cPanel.add(drinkLabel);
		cPanel.add(drinkBox);
		cPanel.add(icedRadioButton);
		cPanel.add(hotRadioButton);
		cPanel.add(addOnLabel);
		cPanel.add(addOnBox);
		cPanel.add(pastryLabel);
		cPanel.add(pastryBox);
		cPanel.add(warmedCheckBox);
		add(cPanel, BorderLayout.CENTER);
	
		
		takeOutLabel = new JLabel("For here or to go?");
		forHereRadioButton = new JRadioButton("For Here");
		toGoRadioButton = new JRadioButton("To Go");
		takeOutGroup = new ButtonGroup();
		takeOutGroup.add(forHereRadioButton);
		takeOutGroup.add(toGoRadioButton);
		coffeeLogoIcon = new ImageIcon("/Users/hannahmengistu/Desktop/coffeePicture.jpg");
		coffeeLogoLabel = new JLabel(coffeeLogoIcon);
		wPanel = new JPanel();
		wPanel.setLayout(new GridLayout (2 ,1));
		wPanel.add(forHereRadioButton);
		wPanel.add(toGoRadioButton);
		wPanel.add(coffeeLogoLabel);
		wPanel2 = new JPanel();
		wPanel2.add(wPanel);
		add(wPanel2, BorderLayout.WEST);
		
		
		commentLabel = new JLabel("Any Additional Comments? ");
		commentTextArea = new JTextArea(5, 10);
		ePanel = new JPanel();
		ePanel.add(commentTextArea);
		ePanel.add(commentLabel);
		add(ePanel, BorderLayout.EAST);
		
		
		orderButton = new JButton("Order");
		orderButton.addActionListener(this);
		printReceiptButton = new JButton("Print Receipt");
		printReceiptButton.addActionListener(this);
		newOrderButton = new JButton("New Order");
		newOrderButton.addActionListener(this);
		exportButton = new JButton("Export Output");
		exportButton.addActionListener(this);
		sPanel = new JPanel();
		sPanel.add(orderButton);
		sPanel.add(printReceiptButton);
		sPanel.add(newOrderButton);
		sPanel.add(exportButton);
		add(sPanel, BorderLayout.SOUTH);
		
		setSize(1000,600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}

	public void actionPerformed(ActionEvent event) {
		if(event.getSource() == orderButton) {
	
			String output = "Order Submitted!!";
			
			JOptionPane.showMessageDialog(null, output);
			
			String URL = "jdbc:mysql://localhost/AlfredCoffeeShop?user=root&password=";
				try {
					Class.forName("com.mysql.jdbc.Driver");
					System.out.println("Connect to JDBC successfully");
					Connection connect = DriverManager.getConnection(URL);
					System.out.println("Connect to MySQL Database Successfully.");
					Statement stmt = connect.createStatement();
					String firstName = firstNameTextField.getText();
					String phone = phoneNumberTextField.getText();
					String location = "";
					if(forHereRadioButton.isSelected()) {
						location = "For Here";
					}
					else if(toGoRadioButton.isSelected()) {
						location = "To Go";
					}
					String drinkType = drinkBox.getSelectedItem().toString();
					String drinkTemp = "";
					if(icedRadioButton.isSelected()) {
						drinkTemp = "Iced";
					}
						else if(hotRadioButton.isSelected()) {
						drinkTemp = "Hot";
						}
					String extras = addOnBox.getSelectedItem().toString();
					String pastry = pastryBox.getSelectedItem().toString();
					String pastryTemp = "";
					if(warmedCheckBox.isSelected() ) {
						pastryTemp = "Warmed";
					} 
						else {
						pastryTemp = "Not warmed";
						}
					String comments = commentTextArea.getText();
					String lastName = lastNameTextField.getText();
					
					String insertCommand = "insert into orders (firstName, phone, location, drinkType, drinkTemp, extras, pastry, pastryTemp, comments, lastName) values ('" + firstName +
																		"', '" + phone +
																		"', '" + location +
																		"', '" + drinkType +
																		"', '" + drinkTemp +
																		"', '" + extras +
																		"', '" + pastry +
																		"', '" + pastryTemp +																		
																		"', '" + comments +
																		"', '" + lastName +
																		"')";
					
							
					System.out.println(insertCommand);
					stmt.execute(insertCommand);
				
				}
				
				catch(ClassNotFoundException cnfe) {
					cnfe.printStackTrace();
				}
				catch(SQLException sqle) {
					sqle.printStackTrace();
			
				}
		}
		else if(event.getSource() == printReceiptButton) {
			
			String fName = firstNameTextField.getText();
			System.out.println("First Name: " + fName);
			
			String lName = lastNameTextField.getText();
			System.out.println("Last Name: " + lName);
			
			String phoneNumber = phoneNumberTextField.getText();
			System.out.println("Phone: " + phoneNumber);
			
			String forHereOrToGo = "";
			if(forHereRadioButton.isSelected()) {
				forHereOrToGo = "For Here";
			}
			else if(toGoRadioButton.isSelected()) {
				forHereOrToGo = "To Go";
			}
			
			String drinkSelected = drinkBox.getSelectedItem().toString();
			System.out.println("Drink: " + drinkSelected);
			
			String pastrySelected = pastryBox.getSelectedItem().toString();
			System.out.println("Pastry: " + pastrySelected);
			
			String extraSelected = addOnBox.getSelectedItem().toString();
			System.out.println("Extra: " + extraSelected);
			
			String temp = "";
			if(icedRadioButton.isSelected()) {
				temp = "Iced";
			}
			else if(hotRadioButton.isSelected()) {
				temp = "Hot";
				}
			
			System.out.println(temp);
			
			String warmed = "";
			if(warmedCheckBox.isSelected() ) {
				warmed = "Warmed";
			} else {
				warmed = "NotWarmed";
			}
			System.out.println(warmed);
			
			String comment = commentTextArea.getText();
			System.out.println("Additional Comments: " + comment);
			
			String output = 
					"--RECEIPT--" +
					"\nFirst Name: " + fName +
					"\nLast Name: " + lName +
					"\nPhone: " + phoneNumber +
					"\n\nDelivery Type: " + forHereOrToGo +
					"\n\nDrink: " + drinkSelected +
					"\nTemperature: " + temp +
					"\n\nPastry: " + pastrySelected +
					"\n " + warmed +
					"\n\nExtra: " + extraSelected +
					"\n\nAdditional Comments: " + comment;
			
			JOptionPane.showMessageDialog(null, output);
			
		}
		
		else if(event.getSource() == newOrderButton) {
			System.out.println("New Order Button Clicked!");
			firstNameTextField.setText("");
			lastNameTextField.setText("");
			phoneNumberTextField.setText("");
			takeOutGroup.clearSelection();
			drinkBox.setSelectedIndex(0);
			tempGroup.clearSelection();
			pastryBox.setSelectedIndex(0);
			warmedCheckBox.setSelected(false);			
			addOnBox.setSelectedIndex(0);
			commentTextArea.setText("");
		}
		
		else if(event.getSource() == exportButton) {
			String fName = firstNameTextField.getText();
		    String lName = lastNameTextField.getText();
		    String phoneNumber = phoneNumberTextField.getText();

		    String forHereOrToGo = "";
		    if(forHereRadioButton.isSelected()) {
		        forHereOrToGo = "For Here";
		    }
		    else if(toGoRadioButton.isSelected()) {
		        forHereOrToGo = "To Go";
		    }

		    String drinkSelected = drinkBox.getSelectedItem().toString();
		    String pastrySelected = pastryBox.getSelectedItem().toString();
		    String extraSelected = addOnBox.getSelectedItem().toString();

		    String temp = "";
		    if(icedRadioButton.isSelected()) {
		        temp = "Iced";
		    }
		    else if(hotRadioButton.isSelected()) {
		        temp = "Hot";
		    }

		    String warmed = "";
		    if(warmedCheckBox.isSelected()) {
		        warmed = "Warmed";
		    } else {
		        warmed = "Not warmed";
		    }

		    String comment = commentTextArea.getText();

		    String outputText =
		            "First Name: " + fName +
		            "\nLast Name: " + lName +
		            "\nPhone: " + phoneNumber +
		            "\n\nDelivery Type: " + forHereOrToGo +
		            "\n\nDrink: " + drinkSelected +
		            "\nTemperature: " + temp +
		            "\n\nPastry: " + pastrySelected +
		            "\n" + warmed +
		            "\n\nExtra: " + extraSelected +
		            "\n\nAdditional Comments: " + comment;

	
		    Socket socket = null;
		    ObjectOutputStream out = null;

		    try {
		    	socket = new Socket(InetAddress.getByName("localhost"), 1095);
				output = new ObjectOutputStream(socket.getOutputStream());
				String message = outputText;
				output.writeObject(message);
				output.flush();
				System.out.println("Message Sent!!");
			}
			catch(UnknownHostException uhe) { uhe.printStackTrace(); }
			catch(IOException ioe) { ioe.printStackTrace(); }
		    }
		}


	public static void main(String[] args) {
		AlfredCoffeeShop app = new AlfredCoffeeShop();
		// TODO Auto-generated method stub

	}

}





