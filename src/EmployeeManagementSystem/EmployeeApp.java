package EmployeeManagementSystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Comparator;

public class EmployeeApp extends JFrame {

    // =====================================================
    // DATA
    // =====================================================

    private ArrayList<Employee> employees;


    // =====================================================
    // FORM COMPONENTS
    // =====================================================

    private JTextField nameField;
    private JTextField idField;
    private JTextField salaryField;
    private JTextField extraField;
    private JTextField searchField;

    private JComboBox<String> employeeTypeBox;


    // =====================================================
    // LABELS
    // =====================================================

    private JLabel extraLabel;
    private JLabel totalLabel;
    private JLabel statusLabel;
    private JLabel formModeLabel;


    // =====================================================
    // TABLE
    // =====================================================

    private JTable employeeTable;
    private DefaultTableModel tableModel;


    // =====================================================
    // BUTTONS
    // =====================================================

    private JButton addButton;
    private JButton editButton;
    private JButton saveButton;
    private JButton clearButton;
    private JButton deleteButton;
    private JButton sortButton;
    private JButton clearSearchButton;


    // =====================================================
    // EDIT MODE
    // =====================================================

    private boolean editMode = false;
    private int editingIndex = -1;


    // =====================================================
    // COLORS
    // =====================================================

    private final Color BLACK =
            new Color(20, 20, 20);

    private final Color DARK_BLACK =
            new Color(29, 29, 29);

    private final Color DARK_GOLD =
            new Color(157, 122, 35);

    private final Color GOLD_TEXT =
            new Color(190, 155, 65);

    private final Color LIGHT_GOLD =
            new Color(245, 237, 211);

    private final Color BACKGROUND =
            new Color(238, 237, 232);

    private final Color WHITE =
            new Color(250, 250, 248);

    private final Color TEXT =
            new Color(45, 45, 45);

    private final Color BORDER =
            new Color(190, 175, 130);


    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public EmployeeApp() {

        employees = FileManager.loadEmployees();

        setTitle(
                "Employee Management System"
        );

        setSize(
                1200,
                750
        );

        setMinimumSize(
                new Dimension(
                        1050,
                        680
                )
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        createGUI();

        updateTable();
    }
    // =====================================================
    // CREATE GUI
    // =====================================================

    private void createGUI() {

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout()
                );

        mainPanel.setBackground(
                BACKGROUND
        );


        // =================================================
        // HEADER
        // =================================================

        JPanel headerPanel =
                new JPanel(
                        new BorderLayout()
                );

        headerPanel.setBackground(
                BLACK
        );

        headerPanel.setBorder(
                new EmptyBorder(
                        18,
                        28,
                        18,
                        28
                )
        );


        JPanel titlePanel =
                new JPanel(
                        new GridLayout(
                                2,
                                1
                        )
                );

        titlePanel.setOpaque(false);


        JLabel titleLabel =
                new JLabel(
                        "EMPLOYEE MANAGEMENT SYSTEM"
                );

        titleLabel.setForeground(
                GOLD_TEXT
        );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        27
                )
        );


        JLabel subtitleLabel =
                new JLabel(
                        "Manage employees, departments and salaries"
                );

        subtitleLabel.setForeground(
                new Color(
                        215,
                        215,
                        210
                )
        );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );


        titlePanel.add(
                titleLabel
        );

        titlePanel.add(
                subtitleLabel
        );


        headerPanel.add(
                titlePanel,
                BorderLayout.WEST
        );


      

       

        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );


        // =================================================
        // CONTENT
        // =================================================

        JPanel contentPanel =
                new JPanel(
                        new BorderLayout(
                                16,
                                16
                        )
                );

        contentPanel.setOpaque(false);

        contentPanel.setBorder(
                new EmptyBorder(
                        16,
                        16,
                        16,
                        16
                )
        );


        // =================================================
        // LEFT FORM
        // =================================================

        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );

        formPanel.setBackground(
                WHITE
        );

        formPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                DARK_GOLD,
                                1
                        ),
                        new EmptyBorder(
                                18,
                                18,
                                18,
                                18
                        )
                )
        );

        formPanel.setPreferredSize(
                new Dimension(
                        360,
                        0
                )
        );


        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        5,
                        5,
                        5,
                        5
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1;


        // =================================================
        // FORM TITLE
        // =================================================

        formModeLabel =
                new JLabel(
                        "ADD NEW EMPLOYEE"
                );

        formModeLabel.setForeground(
                GOLD_TEXT
        );

        formModeLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );


        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;


        formPanel.add(
                formModeLabel,
                gbc
        );


        // =================================================
        // NAME
        // =================================================

        gbc.gridwidth = 1;
        gbc.gridy++;
        gbc.gridx = 0;


        formPanel.add(
                createLabel(
                        "Employee Name"
                ),
                gbc
        );


        nameField =
                createTextField();


        gbc.gridx = 1;


        formPanel.add(
                nameField,
                gbc
        );


        // =================================================
        // ID
        // =================================================

        gbc.gridy++;
        gbc.gridx = 0;


        formPanel.add(
                createLabel(
                        "Employee ID"
                ),
                gbc
        );


        idField =
                createTextField();


        gbc.gridx = 1;


        formPanel.add(
                idField,
                gbc
        );


        // =================================================
        // SALARY
        // =================================================

        gbc.gridy++;
        gbc.gridx = 0;


        formPanel.add(
                createLabel(
                        "Base Salary"
                ),
                gbc
        );


        salaryField =
                createTextField();


        gbc.gridx = 1;


        formPanel.add(
                salaryField,
                gbc
        );


        // =================================================
        // TYPE
        // =================================================

        gbc.gridy++;
        gbc.gridx = 0;


        formPanel.add(
                createLabel(
                        "Employee Type"
                ),
                gbc
        );


        employeeTypeBox =
                new JComboBox<>(
                        new String[]{
                                "Manager",
                                "Developer",
                                "HR"
                        }
                );


        employeeTypeBox.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        employeeTypeBox.setBackground(
                WHITE
        );

        employeeTypeBox.setForeground(
                TEXT
        );


        gbc.gridx = 1;


        formPanel.add(
                employeeTypeBox,
                gbc
        );


        // =================================================
        // EXTRA FIELD
        // =================================================

        gbc.gridy++;
        gbc.gridx = 0;


        extraLabel =
                createLabel(
                        "Manager Bonus"
                );


        formPanel.add(
                extraLabel,
                gbc
        );


        extraField =
                createTextField();


        gbc.gridx = 1;


        formPanel.add(
                extraField,
                gbc
        );


        // =================================================
        // ADD BUTTON
        // =================================================

        addButton =
                createButton(
                        "ADD EMPLOYEE"
                );


        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;


        formPanel.add(
                addButton,
                gbc
        );


        // =================================================
        // EDIT BUTTON
        // =================================================

        editButton =
                createButton(
                        "EDIT SELECTED"
                );


        gbc.gridy++;


        formPanel.add(
                editButton,
                gbc
        );


        // =================================================
        // SAVE BUTTON
        // =================================================

        saveButton =
                createButton(
                        "SAVE CHANGES"
                );


        saveButton.setVisible(
                false
        );


        gbc.gridy++;


        formPanel.add(
                saveButton,
                gbc
        );


        // =================================================
        // CLEAR BUTTON
        // =================================================

        clearButton =
                createButton(
                        "CLEAR FIELDS"
                );


        gbc.gridy++;


        formPanel.add(
                clearButton,
                gbc
        );


        // =================================================
        // DELETE BUTTON
        // =================================================

        deleteButton =
                createButton(
                        "DELETE SELECTED"
                );


        gbc.gridy++;


        formPanel.add(
                deleteButton,
                gbc
        );


        // =================================================
        // SORT BUTTON
        // =================================================

        sortButton =
                createButton(
                        "SORT BY SALARY"
                );


        gbc.gridy++;


        formPanel.add(
                sortButton,
                gbc
        );


        // =================================================
        // RIGHT PANEL
        // =================================================

        JPanel rightPanel =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        rightPanel.setOpaque(false);


        // =================================================
        // SEARCH PANEL
        // =================================================

        JPanel searchPanel =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        searchPanel.setBackground(
                WHITE
        );

        searchPanel.setBorder(
                new EmptyBorder(
                        10,
                        12,
                        10,
                        12
                )
        );


        JLabel searchLabel =
                new JLabel(
                        "SEARCH BY ID"
                );

        searchLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        searchLabel.setForeground(
                GOLD_TEXT
        );


        searchField =
                createTextField();


        clearSearchButton =
                createButton(
                        "SEARCH"
                );

        clearSearchButton.setPreferredSize(
                new Dimension(
                        100,
                        38
                )
        );


        searchPanel.add(
                searchLabel,
                BorderLayout.WEST
        );


        searchPanel.add(
                searchField,
                BorderLayout.CENTER
        );


        searchPanel.add(
                clearSearchButton,
                BorderLayout.EAST
        );


        rightPanel.add(
                searchPanel,
                BorderLayout.NORTH
        );


        // =================================================
        // TABLE
        // =================================================

        String[] columns = {

                "Employee ID",
                "Name",
                "Type",
                "Department",
                "Base Salary",
                "Final Salary"
        };


        tableModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {

                        return false;
                    }
                };


        employeeTable =
                new JTable(
                        tableModel
                );


        employeeTable.setRowHeight(
                36
        );


        employeeTable.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );


        employeeTable.setForeground(
                TEXT
        );


        employeeTable.setBackground(
                WHITE
        );


        employeeTable.setSelectionBackground(
                LIGHT_GOLD
        );


        employeeTable.setSelectionForeground(
                BLACK
        );


        employeeTable.setGridColor(
                new Color(
                        225,
                        223,
                        215
                )
        );


        employeeTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        // =================================================
        // TABLE HEADER
        // =================================================

        employeeTable
                .getTableHeader()
                .setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                13
                        )
                );


        employeeTable
                .getTableHeader()
                .setBackground(
                        BLACK
                );


        employeeTable
                .getTableHeader()
                .setForeground(
                        GOLD_TEXT
                );


        employeeTable
                .getTableHeader()
                .setPreferredSize(
                        new Dimension(
                                0,
                                38
                        )
                );


        // =================================================
        // CENTER TABLE TEXT
        // =================================================

        DefaultTableCellRenderer
                centerRenderer =
                new DefaultTableCellRenderer();


        centerRenderer.setHorizontalAlignment(
                SwingConstants.CENTER
        );


        for (
                int i = 0;
                i < employeeTable.getColumnCount();
                i++
        ) {

            employeeTable
                    .getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(
                            centerRenderer
                    );
        }


        JScrollPane scrollPane =
                new JScrollPane(
                        employeeTable
                );


        scrollPane.setBorder(
                new LineBorder(
                        DARK_GOLD,
                        1
                )
        );


        rightPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // =================================================
        // ADD CONTENT
        // =================================================

        contentPanel.add(
                formPanel,
                BorderLayout.WEST
        );


        contentPanel.add(
                rightPanel,
                BorderLayout.CENTER
        );


        mainPanel.add(
                contentPanel,
                BorderLayout.CENTER
        );


        // =================================================
        // FOOTER
        // =================================================

        JPanel footerPanel =
                new JPanel(
                        new BorderLayout()
                );

        footerPanel.setBackground(
                BLACK
        );

        footerPanel.setBorder(
                new EmptyBorder(
                        9,
                        18,
                        9,
                        18
                )
        );


        totalLabel =
                new JLabel(
                        "Total Employees: 0"
                );


        totalLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );


        totalLabel.setForeground(
                GOLD_TEXT
        );


        statusLabel =
                new JLabel(
                        "Ready"
                );


        statusLabel.setForeground(
                new Color(
                        215,
                        215,
                        210
                )
        );


        footerPanel.add(
                totalLabel,
                BorderLayout.WEST
        );


        footerPanel.add(
                statusLabel,
                BorderLayout.EAST
        );


        mainPanel.add(
                footerPanel,
                BorderLayout.SOUTH
        );


        // =================================================
        // BUTTON EVENTS
        // =================================================

        addButton.addActionListener(
                e -> addEmployee()
        );


        editButton.addActionListener(
                e -> startEditing()
        );


        saveButton.addActionListener(
                e -> saveChanges()
        );


        clearButton.addActionListener(
                e -> resetForm()
        );


        deleteButton.addActionListener(
                e -> deleteEmployee()
        );


        sortButton.addActionListener(
                e -> sortEmployees()
        );

        clearSearchButton.addActionListener(
                e -> searchByID()
        );
        employeeTypeBox.addActionListener(
                e -> updateExtraField()
        );


        // =================================================
        // DOUBLE CLICK EDIT
        // =================================================

        employeeTable.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            MouseEvent e
                    ) {

                        if (
                                e.getClickCount() == 2
                        ) {

                            startEditing();
                        }
                    }
                }
        );


        // =================================================
        // SEARCH
        // =================================================

      

        setContentPane(
                mainPanel
        );
    }


    // =====================================================
    // LABEL
    // =====================================================

    private JLabel createLabel(
            String text
    ) {

        JLabel label =
                new JLabel(
                        text
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        label.setForeground(
                TEXT
        );

        return label;
    }


    // =====================================================
    // TEXT FIELD
    // =====================================================

    private JTextField createTextField() {

        JTextField field =
                new JTextField();

        field.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        field.setForeground(
                TEXT
        );

        field.setBackground(
                WHITE
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                BORDER
                        ),
                        new EmptyBorder(
                                7,
                                8,
                                7,
                                8
                        )
                )
        );

        return field;
    }


    // =====================================================
    // BUTTON
    // =====================================================

    private JButton createButton(
            String text
    ) {

        JButton button =
                new JButton(
                        text
                );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        12
                )
        );

        button.setBackground(
                DARK_GOLD
        );

        button.setForeground(
                new Color(
                        25,
                        25,
                        25
                )
        );

        button.setFocusPainted(
                false
        );

        button.setBorder(
                new LineBorder(
                        DARK_GOLD
                )
        );

        button.setPreferredSize(
                new Dimension(
                        250,
                        40
                )
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
    }


    // =====================================================
    // UPDATE EXTRA FIELD
    // =====================================================

    private void updateExtraField() {

        String type =
                (String) employeeTypeBox.getSelectedItem();

        if (type.equals("Manager")) {

            extraLabel.setText("Manager Bonus");

            extraLabel.setVisible(true);
            extraField.setVisible(true);

            extraField.setEnabled(true);

        } 
        else if (type.equals("Developer")) {

            extraLabel.setText("Years Experience");

            extraLabel.setVisible(true);
            extraField.setVisible(true);

            extraField.setEnabled(true);

        } 
        else {

            // HR does not need extra information

            extraLabel.setVisible(false);
            extraField.setVisible(false);

            extraField.setText("");
        }

        // Refresh the form
        extraLabel.getParent().revalidate();
        extraLabel.getParent().repaint();
    }

    // =====================================================
    // ADD EMPLOYEE
    // =====================================================

    private void addEmployee() {

        try {

            String name = nameField.getText().trim();
            String id = idField.getText().trim();
            String salaryText = salaryField.getText().trim();

            String type =
                    (String) employeeTypeBox.getSelectedItem();


            // Check name
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter employee name."
                );
                return;
            }


            // Check ID
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter employee ID."
                );
                return;
            }


            // Check salary
            if (salaryText.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter salary."
                );
                return;
            }


            double salary =
                    Double.parseDouble(salaryText);


            if (salary <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Salary must be greater than 0."
                );
                return;
            }


            // Check duplicate ID
            for (Employee employee : employees) {

                if (employee.getEmployeeID()
                        .equalsIgnoreCase(id)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "This Employee ID already exists."
                    );

                    return;
                }
            }


            Employee employee;


            // ==============================
            // MANAGER
            // ==============================

            if (type.equals("Manager")) {

                String bonusText =
                        extraField.getText().trim();


                if (bonusText.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please enter manager bonus."
                    );

                    return;
                }


                double bonus =
                        Double.parseDouble(
                                bonusText
                        );


                if (bonus < 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Bonus cannot be negative."
                    );

                    return;
                }


                employee =
                        new Manager(
                                name,
                                id,
                                salary,
                                bonus
                        );
            }


            // ==============================
            // DEVELOPER
            // ==============================

            else if (type.equals("Developer")) {

                String experienceText =
                        extraField.getText().trim();


                if (experienceText.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please enter years of experience."
                    );

                    return;
                }


                int experience =
                        Integer.parseInt(
                                experienceText
                        );


                if (experience < 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Experience cannot be negative."
                    );

                    return;
                }


                employee =
                        new Developer(
                                name,
                                id,
                                salary,
                                experience
                        );
            }


            // ==============================
            // HR
            // ==============================

            else {

                employee =
                        new HR(
                                name,
                                id,
                                salary
                        );
            }


            // ==============================
            // ADD EMPLOYEE
            // ==============================

            employees.add(employee);

            FileManager.saveEmployees(employees);

            updateTable();

            // Clear fields for NEXT employee
            nameField.setText("");
            idField.setText("");
            salaryField.setText("");
            extraField.setText("");


            // Keep Manager selected
            employeeTypeBox.setSelectedIndex(0);


            statusLabel.setText(
                    "Employee added successfully!"
            );


            nameField.requestFocus();


        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =====================================================
    // START EDIT
    // =====================================================

    private void startEditing() {

        int selectedRow =
                employeeTable
                        .getSelectedRow();


        if (
                selectedRow == -1
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee first.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        int modelRow =
                employeeTable
                        .convertRowIndexToModel(
                                selectedRow
                        );


        String id =
                tableModel
                        .getValueAt(
                                modelRow,
                                0
                        )
                        .toString();


        editingIndex = -1;


        for (
                int i = 0;
                i < employees.size();
                i++
        ) {

            if (
                    employees
                            .get(i)
                            .getEmployeeID()
                            .equalsIgnoreCase(id)
            ) {

                editingIndex = i;

                break;
            }
        }


        if (
                editingIndex == -1
        ) {

            return;
        }


        Employee employee =
                employees.get(
                        editingIndex
                );


        nameField.setText(
                employee.getName()
        );


        idField.setText(
                employee.getEmployeeID()
        );


        salaryField.setText(
                String.valueOf(
                        employee.getBaseSalary()
                )
        );


        if (
                employee instanceof Manager
        ) {

            employeeTypeBox.setSelectedItem(
                    "Manager"
            );


            Manager manager =
                    (Manager) employee;


            extraField.setText(
                    String.valueOf(
                            manager.getManagerBonus()
                    )
            );


        } else if (
                employee instanceof Developer
        ) {

            employeeTypeBox.setSelectedItem(
                    "Developer"
            );


            Developer developer =
                    (Developer) employee;


            extraField.setText(
                    String.valueOf(
                            developer
                                    .getYearsExperience()
                    )
            );


        } else {

            employeeTypeBox.setSelectedItem(
                    "HR"
            );

            extraField.setText("");
        }


        editMode = true;


        formModeLabel.setText(
                "EDIT EMPLOYEE"
        );


        idField.setEnabled(
                false
        );


        addButton.setVisible(
                false
        );


        saveButton.setVisible(
                true
        );


        statusLabel.setText(
                "Editing employee: " + id
        );


        refreshGUI();
    }


    // =====================================================
    // SAVE EDIT
    // =====================================================

 // =====================================================
 // SAVE EDIT
 // =====================================================

 private void saveChanges() {

     if (
             !editMode
             ||
             editingIndex == -1
     ) {

         return;
     }


     try {

         String name =
                 nameField.getText().trim();


         String salaryText =
                 salaryField.getText().trim();


         String type =
                 (String)
                 employeeTypeBox
                         .getSelectedItem();


         // Check name and salary
         if (
                 name.isEmpty()
                 ||
                 salaryText.isEmpty()
         ) {

             throw new IllegalArgumentException(
                     "Please fill all required fields."
             );
         }


         double salary =
                 Double.parseDouble(
                         salaryText
                 );


         if (salary <= 0) {

             throw new IllegalArgumentException(
                     "Salary must be positive."
             );
         }


         // Keep original employee ID
         String id =
                 employees
                         .get(editingIndex)
                         .getEmployeeID();


         Employee updatedEmployee;


         // =========================================
         // MANAGER
         // =========================================

         if (
                 type.equals("Manager")
         ) {

             String bonusText =
                     extraField
                             .getText()
                             .trim();


             if (bonusText.isEmpty()) {

                 throw new IllegalArgumentException(
                         "Please enter manager bonus."
                 );
             }


             double bonus =
                     Double.parseDouble(
                             bonusText
                     );


             if (bonus < 0) {

                 throw new IllegalArgumentException(
                         "Bonus cannot be negative."
                 );
             }


             updatedEmployee =
                     new Manager(
                             name,
                             id,
                             salary,
                             bonus
                     );


         }


         // =========================================
         // DEVELOPER
         // =========================================

         else if (
                 type.equals("Developer")
         ) {

             String experienceText =
                     extraField
                             .getText()
                             .trim();


             if (experienceText.isEmpty()) {

                 throw new IllegalArgumentException(
                         "Please enter years of experience."
                 );
             }


             int experience =
                     Integer.parseInt(
                             experienceText
                     );


             if (experience < 0) {

                 throw new IllegalArgumentException(
                         "Experience cannot be negative."
                 );
             }


             updatedEmployee =
                     new Developer(
                             name,
                             id,
                             salary,
                             experience
                     );


         }


         // =========================================
         // HR
         // =========================================

         else {

             updatedEmployee =
                     new HR(
                             name,
                             id,
                             salary
                     );
         }


         // =========================================
         // UPDATE ARRAYLIST
         // =========================================

         employees.set(
                 editingIndex,
                 updatedEmployee
         );


         // =========================================
         // SAVE TO FILE
         // =========================================

         FileManager.saveEmployees(
                 employees
         );


         // =========================================
         // REFRESH TABLE
         // =========================================

         updateTable();


         // =========================================
         // RESET FORM
         // =========================================

         resetForm();


         statusLabel.setText(
                 "Employee updated successfully"
         );


     } catch (
             NumberFormatException ex
     ) {

         JOptionPane.showMessageDialog(
                 this,
                 "Please enter valid numeric values.",
                 "Invalid Input",
                 JOptionPane.ERROR_MESSAGE
         );


     } catch (
             IllegalArgumentException ex
     ) {

         JOptionPane.showMessageDialog(
                 this,
                 ex.getMessage(),
                 "Input Error",
                 JOptionPane.ERROR_MESSAGE
         );
     }
 }
    // =====================================================
    // DELETE
    // =====================================================

    private void deleteEmployee() {

        int selectedRow =
                employeeTable.getSelectedRow();


        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        int modelRow =
                employeeTable.convertRowIndexToModel(
                        selectedRow
                );


        String id =
                tableModel
                        .getValueAt(
                                modelRow,
                                0
                        )
                        .toString();


        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete employee " + id + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (choice == JOptionPane.YES_OPTION) {

            for (int i = 0; i < employees.size(); i++) {

                if (
                        employees
                                .get(i)
                                .getEmployeeID()
                                .equalsIgnoreCase(id)
                ) {

                    employees.remove(i);

                    // SAVE UPDATED DATA TO FILE
                    FileManager.saveEmployees(employees);

                    break;
                }
            }


            // Refresh table
            updateTable();


            statusLabel.setText(
                    "Employee deleted successfully"
            );
        }
    }
    private void searchByID() {

        String searchID =
                searchField.getText().trim();

        if (searchID.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter an Employee ID.",
                    "Search",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        Employee foundEmployee = null;


        // Search employee by ID
        for (Employee employee : employees) {

            if (employee.getEmployeeID()
                    .equalsIgnoreCase(searchID)) {

                foundEmployee = employee;
                break;
            }
        }


        // Employee not found
        if (foundEmployee == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Employee ID " + searchID
                            + " was not found.",
                    "Search Result",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }


        // Open new window
        showEmployeeWindow(foundEmployee);
    }
    private void showEmployeeWindow(
            Employee employee
    ) {

        JFrame resultFrame =
                new JFrame(
                        "Employee Search Result"
                );


        resultFrame.setSize(
                500,
                500
        );


        resultFrame.setLocationRelativeTo(
                this
        );


        resultFrame.setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );


        resultFrame.setLayout(
                new BorderLayout()
        );


        // =========================================
        // HEADER
        // =========================================

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );


        header.setBackground(
                BLACK
        );


        header.setBorder(
                new EmptyBorder(
                        20,
                        25,
                        20,
                        25
                )
        );


        JLabel title =
                new JLabel(
                        "EMPLOYEE DETAILS"
                );


        title.setForeground(
                GOLD_TEXT
        );


        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );


        header.add(
                title,
                BorderLayout.WEST
        );


        resultFrame.add(
                header,
                BorderLayout.NORTH
        );


        // =========================================
        // DETAILS PANEL
        // =========================================

        JPanel detailsPanel =
                new JPanel(
                        new GridLayout(
                                6,
                                2,
                                12,
                                18
                        )
                );


        detailsPanel.setBackground(
                WHITE
        );


        detailsPanel.setBorder(
                new EmptyBorder(
                        30,
                        35,
                        30,
                        35
                )
        );


        String type;


        if (employee instanceof Manager) {

            type = "Manager";

        } else if (employee instanceof Developer) {

            type = "Developer";

        } else {

            type = "HR";
        }


        addDetail(
                detailsPanel,
                "Employee ID",
                employee.getEmployeeID()
        );


        addDetail(
                detailsPanel,
                "Name",
                employee.getName()
        );


        addDetail(
                detailsPanel,
                "Employee Type",
                type
        );


        addDetail(
                detailsPanel,
                "Department",
                employee.getDepartment()
        );


        addDetail(
                detailsPanel,
                "Base Salary",
                String.format(
                        "%,.2f",
                        employee.getBaseSalary()
                )
        );


        addDetail(
                detailsPanel,
                "Final Salary",
                String.format(
                        "%,.2f",
                        employee.getSalary()
                )
        );


        resultFrame.add(
                detailsPanel,
                BorderLayout.CENTER
        );


        // =========================================
        // CLOSE BUTTON
        // =========================================

        JPanel bottomPanel =
                new JPanel();


        bottomPanel.setBackground(
                WHITE
        );


        bottomPanel.setBorder(
                new EmptyBorder(
                        0,
                        20,
                        20,
                        20
                )
        );


        JButton closeButton =
                createButton(
                        "CLOSE"
                );


        closeButton.addActionListener(
                e -> resultFrame.dispose()
        );


        bottomPanel.add(
                closeButton
        );


        resultFrame.add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        resultFrame.setVisible(
                true
        );
    }
    private void addDetail(
            JPanel panel,
            String label,
            String value
    ) {

        JLabel labelText =
                new JLabel(
                        label
                );


        labelText.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );


        labelText.setForeground(
                GOLD_TEXT
        );


        JLabel valueText =
                new JLabel(
                        value
                );


        valueText.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        valueText.setForeground(
                TEXT
        );


        panel.add(
                labelText
        );


        panel.add(
                valueText
        );
    }
    // =====================================================
    // UPDATE TABLE
    // =====================================================

    private void updateTable() {

        tableModel.setRowCount(0);


        for (
                Employee employee :
                employees
        ) {

            String type;


            if (
                    employee instanceof Manager
            ) {

                type = "Manager";

            } else if (
                    employee instanceof Developer
            ) {

                type = "Developer";

            } else {

                type = "HR";
            }


            Object[] row = {

                    employee.getEmployeeID(),

                    employee.getName(),

                    type,

                    employee.getDepartment(),

                    String.format(
                            "%,.2f",
                            employee.getBaseSalary()
                    ),

                    String.format(
                            "%,.2f",
                            employee.getSalary()
                    )
            };


            tableModel.addRow(
                    row
            );
        }


        totalLabel.setText(
                "Total Employees: "
                        + employees.size()
        );
    }


    // =====================================================
    // RESET FORM
    // =====================================================

    private void resetForm() {

        nameField.setText("");

        idField.setText("");

        salaryField.setText("");

        extraField.setText("");

        employeeTypeBox.setSelectedIndex(
                0
        );

        idField.setEnabled(
                true
        );

        editMode = false;

        editingIndex = -1;

        formModeLabel.setText(
                "ADD NEW EMPLOYEE"
        );

        addButton.setVisible(
                true
        );

        saveButton.setVisible(
                false
        );

        updateExtraField();

        refreshGUI();

        nameField.requestFocus();
    }


    // =====================================================
    // SORT
    // =====================================================

    private void sortEmployees() {

        if (employees.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "There are no employees to sort.",
                    "Sort Employees",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }


        // Create a separate list
        ArrayList<Employee> sortedEmployees =
                new ArrayList<>(employees);


        // Sort by final salary
        sortedEmployees.sort(
                new Comparator<Employee>() {

                    @Override
                    public int compare(
                            Employee a,
                            Employee b
                    ) {

                        return Double.compare(
                                a.getSalary(),
                                b.getSalary()
                        );
                    }
                }
        );


        // Open sorted employee window
        showSortedEmployeesWindow(
                sortedEmployees
        );
    }
    private void showSortedEmployeesWindow(
            ArrayList<Employee> sortedEmployees
    ) {

        JFrame sortFrame =
                new JFrame(
                        "Employees Sorted by Salary"
                );


        sortFrame.setSize(
                900,
                550
        );


        sortFrame.setLocationRelativeTo(
                this
        );


        sortFrame.setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );


        sortFrame.setLayout(
                new BorderLayout()
        );


        // =========================================
        // HEADER
        // =========================================

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );


        header.setBackground(
                BLACK
        );


        header.setBorder(
                new EmptyBorder(
                        18,
                        25,
                        18,
                        25
                )
        );


        JLabel title =
                new JLabel(
                        "EMPLOYEES SORTED BY SALARY"
                );


        title.setForeground(
                GOLD_TEXT
        );


        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );


        header.add(
                title,
                BorderLayout.WEST
        );


        sortFrame.add(
                header,
                BorderLayout.NORTH
        );


        // =========================================
        // TABLE
        // =========================================

        String[] columns = {

                "Rank",
                "Employee ID",
                "Name",
                "Type",
                "Department",
                "Base Salary",
                "Final Salary"
        };


        DefaultTableModel sortedModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {

                        return false;
                    }
                };


        int rank = 1;


        for (
                Employee employee :
                sortedEmployees
        ) {

            String type;


            if (
                    employee instanceof Manager
            ) {

                type = "Manager";

            } else if (
                    employee instanceof Developer
            ) {

                type = "Developer";

            } else {

                type = "HR";
            }


            Object[] row = {

                    rank,

                    employee.getEmployeeID(),

                    employee.getName(),

                    type,

                    employee.getDepartment(),

                    String.format(
                            "%,.2f",
                            employee.getBaseSalary()
                    ),

                    String.format(
                            "%,.2f",
                            employee.getSalary()
                    )
            };


            sortedModel.addRow(
                    row
            );


            rank++;
        }


        JTable sortedTable =
                new JTable(
                        sortedModel
                );


        sortedTable.setRowHeight(
                35
        );


        sortedTable.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );


        sortedTable.setBackground(
                WHITE
        );


        sortedTable.setForeground(
                TEXT
        );


        sortedTable.setSelectionBackground(
                LIGHT_GOLD
        );


        sortedTable.setSelectionForeground(
                BLACK
        );


        sortedTable.getTableHeader()
                .setBackground(
                        BLACK
                );


        sortedTable.getTableHeader()
                .setForeground(
                        GOLD_TEXT
                );


        sortedTable.getTableHeader()
                .setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                13
                        )
                );


        sortedTable.getTableHeader()
                .setPreferredSize(
                        new Dimension(
                                0,
                                38
                        )
                );


        // Center table content
        DefaultTableCellRenderer
                centerRenderer =
                new DefaultTableCellRenderer();


        centerRenderer.setHorizontalAlignment(
                SwingConstants.CENTER
        );


        for (
                int i = 0;
                i < sortedTable.getColumnCount();
                i++
        ) {

            sortedTable
                    .getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(
                            centerRenderer
                    );
        }


        JScrollPane scrollPane =
                new JScrollPane(
                        sortedTable
                );


        scrollPane.setBorder(
                new LineBorder(
                        DARK_GOLD,
                        1
                )
        );


        sortFrame.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // =========================================
        // CLOSE BUTTON
        // =========================================

        JPanel bottomPanel =
                new JPanel();


        bottomPanel.setBackground(
                WHITE
        );


        bottomPanel.setBorder(
                new EmptyBorder(
                        10,
                        10,
                        15,
                        10
                )
        );


        JButton closeButton =
                createButton(
                        "CLOSE"
                );


        closeButton.addActionListener(
                e -> sortFrame.dispose()
        );


        bottomPanel.add(
                closeButton
        );


        sortFrame.add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        sortFrame.setVisible(
                true
        );
    }

    // =====================================================
    // SEARCH
    // =====================================================

    private void filterTable() {

        String text =
                searchField
                        .getText()
                        .trim();


        TableRowSorter<DefaultTableModel>
                sorter =
                new TableRowSorter<>(
                        tableModel
                );


        employeeTable.setRowSorter(
                sorter
        );


        if (
                text.isEmpty()
        ) {

            sorter.setRowFilter(
                    null
            );

        } else {

            sorter.setRowFilter(
                    RowFilter.regexFilter(
                            "(?i)"
                                    + java.util.regex.Pattern
                                            .quote(text)
                    )
            );
        }
    }


    // =====================================================
    // REFRESH GUI
    // =====================================================

    private void refreshGUI() {

        getContentPane()
                .revalidate();

        getContentPane()
                .repaint();
    }


    // =====================================================
    // MAIN
    // =====================================================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(
                () -> {

                    EmployeeApp app =
                            new EmployeeApp();

                    app.setVisible(
                            true
                    );
                }
        );
    }
}