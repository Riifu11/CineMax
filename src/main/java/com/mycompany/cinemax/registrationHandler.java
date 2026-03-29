package com.mycompany.cinemax;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.text.DecimalFormat;
import java.util.LinkedList;
import javax.swing.JOptionPane;

public class registrationHandler {

    public static LinkedList<signUpPath> list;
    String location;

    public registrationHandler() {
        File file = new File("");
        location = file.getAbsolutePath() + "\\Accounts\\";

        initAccInfo();
    }

    public String[] listOfAccount() {
        File folder = new File(location);
        File[] listOfFiles = folder.listFiles();

        if (listOfFiles == null) {
            return new String[0];
        }

        String[] accounts = new String[listOfFiles.length];
        int ctr = 0;
        for (File file : listOfFiles) {
            if (file.isFile()) {
                accounts[ctr] = file.getName();
                ctr++;
            }
        }
        return accounts;
    }

    public File createFile() {
        DecimalFormat df = new DecimalFormat("0000");
        double accountID = 0000;

        String[] accounts = listOfAccount();

        for (String check : accounts) {
            if (check.equals(df.format(accountID) + ".txt")) {
                accountID++;
            }
        }

        System.out.println(df.format(accountID) + ".txt");

        File acc = new File(location + df.format(accountID) + ".txt");

        try {
            acc.createNewFile();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }

        return acc;
    }

    public void createAccount(String fullName, String username, String email,
            String pass) {
        //This method is to allow user to add or create account

        File file = createFile();
        int flag = 0;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getUserName().equals(username)) {
                String x = "Account Username already exists.";
                JOptionPane.showMessageDialog(null, x);
                flag = 0;
                return;
            } else {
                flag = 1;
            }
        }

        if (flag == 1) {
            try {
                FileWriter fw = new FileWriter(file);
                fw.write("Name: " + fullName + "\n");
                fw.append("Username: " + username + "\n");
                fw.append("Email: " + email + "\n");
                fw.append("Password: " + pass);
                fw.flush();
                initAccInfo();
                String x = "Account Created";
                JOptionPane.showMessageDialog(null, x);
            } catch (Exception e) {
                System.out.println("Error(createAccount): " + e);
            }
        }
        if (!isValidGmail(email)) {
            JOptionPane.showMessageDialog(null, "Invalid "
                    + "email address. Please use a valid Gmail account.");
            return; // Exit if email is invalid
        }
    }

    //method for gmail
    public boolean isValidGmail(String email) {
        // Regex to match a valid Gmail address
        String gmailRegex = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";

        // Check if email matches the pattern
        return email.matches(gmailRegex);
    }

    public void loginAccount(String username, String password) {
        //This method is to allow user to login
        int flag = 0;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getUserName().equals(username)) {
                if (list.get(i).getPassword().equals(password)) {
                    String x = "Login Successful";
                    JOptionPane.showMessageDialog(null, x);
                    flag = 0;
                    break;
                } else {
                    String x = "Username and Password does not match.";
                    JOptionPane.showMessageDialog(null, x);
                    flag = 0;
                    break;
                }
            } else {
                flag = 1;
            }
        }

        if (flag == 1) {
            String x = "Account does not exist.";
            JOptionPane.showMessageDialog(null, x);
        }
    }

    public void initAccInfo() {
        list = new LinkedList<>();
        String[] accounts = listOfAccount();

        for (String acc : accounts) {
            File file = new File(location + acc);
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String tempName = br.readLine();
                String tempUsername = br.readLine();
                String tempEmail = br.readLine();
                String tempPassword = br.readLine();

                String name = tempName.substring(6).trim();
                String username = tempUsername.substring(10).trim();
                String email = tempEmail.substring(7).trim();
                String password = tempPassword.substring(10).trim();

                signUpPath account = new signUpPath(name, username,
                         email, password);
                list.add(account);

            } catch (Exception e) {
                System.out.println("Error(initAccInfo): Unable to load account "
                        + "from " + file.getName() + " - " + e.getMessage());
            }
        }
    }
}
