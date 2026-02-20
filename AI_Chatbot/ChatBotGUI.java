import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class ChatBotGUI {

    private JFrame frame;
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    // Rule-based responses
    private Map<String, String> botResponses;

    public ChatBotGUI() {
        initializeResponses();
        initializeGUI();
    }

    private void initializeResponses() {
        botResponses = new HashMap<>();
        botResponses.put("hello", "Hello! How can I help you today?");
        botResponses.put("hi", "Hi there! How are you?");
        botResponses.put("how are you", "I'm just a bot, but I'm doing great!");
        botResponses.put("what is your name", "I'm ChatBot, your virtual assistant.");
        botResponses.put("bye", "Goodbye! Have a nice day.");
    }

    private void initializeGUI() {
        frame = new JFrame("AI ChatBot");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        sendButton = new JButton("Send");

        sendButton.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        frame.getContentPane().setLayout(new BorderLayout());
        frame.getContentPane().add(scrollPane, BorderLayout.CENTER);
        frame.getContentPane().add(panel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private void sendMessage() {
        String userMessage = inputField.getText().trim();
        if (userMessage.isEmpty()) return;

        chatArea.append("You: " + userMessage + "\n");

        String botReply = getBotResponse(userMessage.toLowerCase());
        chatArea.append("Bot: " + botReply + "\n\n");

        inputField.setText("");
    }

    private String getBotResponse(String message) {
        // Simple NLP: keyword matching
        for (String key : botResponses.keySet()) {
            if (message.contains(key)) {
                return botResponses.get(key);
            }
        }
        return "I'm not sure how to respond to that.";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ChatBotGUI::new);
    }
}

