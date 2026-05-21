/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quick_chato;

/**
 *
 * @author Student
 */
class Message {

    static boolean printMessages() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static String returnTotalMessages() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Message(int par, String string, String hi_Mike_can_you_join_us_for_dinner_tonigh) {
    }
    
   public void testCheckRecipientCellSuccess() {

        Message msg =
                new Message(
                        1,
                        "+27718693002",
                        "Hi Mike, can you join us for dinner tonight?"
                );

        assertEquals(2, "Cell phone number successfully captured.");
    }

  
    public void testCheckRecipientCellFail() {

        Message msg =
                new Message(
                        2,
                        "08575975889",
                        "Hi Keegan, did you receive the payment?"
                );

        assertEquals(2, "Cell phone number incorrectly formatted or does not contain international code.");
    }

    public void testTotalMessages() {

        Message.sentMessages.clear();

        Message msg1 =
                new Message(
                        1,
                        "+27718693002",
                        "Hello"
                );

        msg1.SentMessage(1);

        Message msg2 =
                new Message(
                        2,
                        "+27831234567",
                        "Hi"
                );

        msg2.SentMessage(1);

        assertEquals(
                2,
                Message.returnTotalMessages()
        );
    }

 
    public void testMessageHash() {

        Message msg =
                new Message(
                        1,
                        "+27718693002",
                        "Hi Mike"
                );

        String hash =
                msg.createMessageHash();

        assertTrue(hash.contains("HI"));
    }

    String createMessageHash() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String getMessageID() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    boolean checkRecipientCell() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    boolean SentMessage(int choice) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertEquals(int par, String cell_phone_number_successfully_captured) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertTrue(boolean contains) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static class sentMessages {

        private static void clear() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        public sentMessages() {
        }
    }
}