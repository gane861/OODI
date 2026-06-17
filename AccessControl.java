/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adhealth;

import javax.swing.*;

public class AccessControl {

    private static final String STAFF_PASSWORD = "admin123";

    public static boolean verifyStaff(JFrame parent) {
        JPasswordField passwordField = new JPasswordField();

        int option = JOptionPane.showConfirmDialog(
                parent,
                passwordField,
                "Staff Verification Required",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option == JOptionPane.OK_OPTION) {
            String password = new String(passwordField.getPassword());

            if (password.equals(STAFF_PASSWORD)) {
                JOptionPane.showMessageDialog(parent, "Verification successful. Staff access granted.");
                return true;
            } else {
                JOptionPane.showMessageDialog(parent, "Access denied. Only staff can continue.");
                return false;
            }
        }

        return false;
    }
}