import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
public class Chatbot {

    static JPanel chatPanel;
    static JScrollPane scrollPane;

    public static void main(String[] args) {

        JFrame frame = new JFrame("AI Chatbot");
        frame.setSize(600, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        Color bg = new Color(20, 25, 45);
        Color purple = new Color(120, 90, 255);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(35, 40, 70));
        header.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel title = new JLabel("AI Assistant");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel subtitle = new JLabel("Online | Ready to help");
        subtitle.setForeground(new Color(170, 180, 210));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(false);
        titlePanel.add(title);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        // Chat area
        chatPanel = new JPanel();
        chatPanel.setLayout(new BoxLayout(chatPanel, BoxLayout.Y_AXIS));
        chatPanel.setBackground(bg);
        chatPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        scrollPane = new JScrollPane(chatPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(bg);

        // Input area
        JPanel bottom = new JPanel(new BorderLayout(10, 10));
        bottom.setBackground(new Color(35, 40, 70));
        bottom.setBorder(new EmptyBorder(15, 15, 15, 15));

        JTextField input = new JTextField();
        input.setFont(new Font("Arial", Font.PLAIN, 16));
        input.setForeground(Color.WHITE);
        input.setBackground(new Color(50, 55, 85));
        input.setCaretColor(Color.WHITE);
        input.setBorder(new CompoundBorder(
            new LineBorder(new Color(90, 95, 130), 1, true),
            new EmptyBorder(10, 12, 10, 12)
        ));

        JButton send = new JButton("Send");
        send.setBackground(purple);
        send.setForeground(Color.WHITE);
        send.setFocusPainted(false);
        send.setFont(new Font("Arial", Font.BOLD, 14));

        JButton clear = new JButton("Clear Chat");
        clear.setBackground(new Color(70, 75, 105));
        clear.setForeground(Color.WHITE);
        clear.setFocusPainted(false);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        buttons.setOpaque(false);
        buttons.add(clear);
        buttons.add(send);

        bottom.add(input, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.EAST);

        // Send message
        Runnable sendMessage = () -> {
    String message = input.getText().trim();

    if (!message.isEmpty()) {

        addMessage("You", message, true);
        saveChatHistory("You: " + message);

        String response = getResponse(message);

        addMessage("AI Bot", response, false);
        saveChatHistory("AI Bot: " + response);

        input.setText("");
    }
};
        send.addActionListener(e -> sendMessage.run());
        input.addActionListener(e -> sendMessage.run());

        // Clear chat
        clear.addActionListener(e -> chatPanel.removeAll());

        clear.addActionListener(e -> {
            chatPanel.removeAll();

            chatPanel.revalidate();
            chatPanel.repaint();

            try {
                FileWriter writer = new FileWriter("chat_history.txt", false);
                writer.close();
            } catch (IOException ex) {
                System.out.println("Unable to clear chat history.");
            }
       });
        // Welcome message
        addMessage("AI Bot",
            "Hello! Welcome to AI Assistant. How can I help you?",
            false);

        frame.add(header, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    // Display chat messages
    public static void addMessage(
        String sender, String message, boolean user) {

        JPanel row = new JPanel(new FlowLayout(
            user ? FlowLayout.RIGHT : FlowLayout.LEFT));

        row.setBackground(new Color(20, 25, 45));
        row.setMaximumSize(new Dimension(550, 1000));

        JLabel label = new JLabel(
            "<html><div style='width:260px;'>" +
            "<b>" + sender + "</b><br>" +
            message.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;") +
            "</div></html>"
        );

        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, 14));

        label.setOpaque(true);
        label.setBackground(user
            ? new Color(95, 75, 210)
            : new Color(55, 65, 100));

        label.setBorder(new EmptyBorder(12, 15, 12, 15));

        row.add(label);
        chatPanel.add(row);
        chatPanel.add(Box.createVerticalStrut(12));

        chatPanel.revalidate();
        chatPanel.repaint();

        SwingUtilities.invokeLater(() -> {
            JScrollBar bar = scrollPane.getVerticalScrollBar();
            bar.setValue(bar.getMaximum());
        });
    }

    // Chatbot responses
    
       public static String getResponse(String message) {

    message = message.toLowerCase().trim();

    if (message.equals("hi") ||
        message.equals("hello") ||
        message.equals("hey")) {
        return "Hello! Welcome to AI Assistant!";
    }

    else if (message.contains("how are you")) {
        return "I am doing great! Thanks for asking.";
    }

    else if (message.contains("your name")) {
        return "I am your AI Assistant.";
    }

    else if (message.contains("good morning")) {
        return "Good morning! Have a wonderful day!";
    }

    else if (message.contains("good night")) {
        return "Good night! Sweet dreams!";
    }

    else if (message.contains("thank")) {
        return "You are welcome!";
    }

    else if (message.contains("help")) {
        return "Sure! Tell me what you need help with.";
    }

    else if (message.contains("java")) {
        return "Java is a popular programming language.";
    }

    else if (message.contains("what is ai") ||
             message.equals("ai")) {
        return "AI stands for Artificial Intelligence.";
    }

    else if (message.contains("bye")) {
        return "Goodbye! Have a great day!";
    }

    else {
        return "Sorry, I don't understand. Ask me differently!";
    }
}
        public static void saveChatHistory(String message) {
    try {
        FileWriter writer =
            new FileWriter("chat_history.txt", true);

        writer.write(message + "\n");
        writer.close();

    } catch (IOException e) {
        System.out.println("Unable to save chat history.");
    }
}
}