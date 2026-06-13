import java.awt.*;
import javax.swing.*;
import java.util.*;
class swing1 extends JFrame
{
 private JTextField rollNumberTextField;
 private JTextField nameTextField;
 private JLabel rollNumberLabel;
 private JLabel nameLabel;
 private JRadioButton maleRadioButton;
 private JRadioButton femaleRadioButton;
 private ButtonGroup genderGroup;
 private JLabel genderLabel;
 private JCheckBox isIndianCheckBox;
 private JLabel cityLabel;
 private JComboBox cityComboBox;
 private JList hobbiesList;  
 private JLabel hobbiesLabel;
 
 private JButton saveButton;
 private JButton cancelButton;
 private Container container;
 
 swing1()
 {
  rollNumberLabel = new JLabel("Roll Number");
  rollNumberTextField = new JTextField(20);
  nameLabel = new JLabel("Name");
  nameTextField = new JTextField(20);
  maleRadioButton = new JRadioButton("Male");
  femaleRadioButton = new JRadioButton("Female"); 
  genderLabel = new JLabel("Gender");
  genderGroup = new ButtonGroup();
  isIndianCheckBox = new JCheckBox("Is Indian");
  cityLabel = new JLabel("City");
  cityComboBox = new JComboBox();
  cityComboBox.addItem("ujjain");
  cityComboBox.addItem("dewas");
  cityComboBox.addItem("Indore");
  cityComboBox.addItem("bhopal");
  hobbiesLabel = new JLabel("Hobbies");
  Vector hobbies = new Vector();
  
  hobbies.addElement("Swimming");
  hobbies.addElement("Cooking");
  hobbies.addElement("Dancing");
  hobbies.addElement("Singing");
  
  hobbiesList = new JList(hobbies);
  saveButton = new JButton("Save");
  cancelButton = new JButton("Cancel");
  container = getContentPane();
  container.setLayout(new FlowLayout());
  container.add(rollNumberLabel);
  container.add(rollNumberTextField); 
  container.add(nameLabel);
  container.add(nameTextField);
  container.add(genderLabel);
  container.add(maleRadioButton);
  container.add(femaleRadioButton);
  container.add(isIndianCheckBox);
  container.add(cityLabel);
  container.add(cityComboBox);
  container.add(hobbiesLabel); 
  container.add(hobbiesList);
  container.add(saveButton);
  container.add(cancelButton);
 
  setLocation(100,100);
  setSize(600,600);
  setVisible(true);
  setDefaultCloseOperation(EXIT_ON_CLOSE);
 }
}
class swing1psp
{
 public static void main(String gg[])
 {
  swing1 s = new swing1();
 }
}