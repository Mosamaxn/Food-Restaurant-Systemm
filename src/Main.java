import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class Main extends JFrame {

    private final Color purple = new Color(82, 24, 155);
    private final Color pale = new Color(248, 245, 252);
    private final Color dark = new Color(48, 35, 65);

    private final ArrayList<Food> foods = new ArrayList<>();
    private final ArrayList<Food> cart = new ArrayList<>();

    private String customerName = "Customer";
    private String paymentMethod = "Cash on Delivery";
    private Food selectedFood;

    public Main() {
        setTitle("Food Ordering System");
        setSize(430, 780);
        setMinimumSize(new Dimension(390, 680));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(pale);

        addFoods();
        showPage(loginPage());
    }

    private void addFoods() {
        foods.add(new Food("Burger", 5000, "images/burger.jpg",
                "Juicy burger with fresh vegetables and cheese."));

        foods.add(new Food("Pizza", 8000, "images/pizza.jpg",
                "Pizza with cheese and tomato sauce."));

        foods.add(new Food("Chicken", 7000, "images/chicken.jpg",
                "Crispy fried chicken."));

        foods.add(new Food("Sandwich", 4000, "images/sandwich.jpg",
                "Fresh sandwich with tasty filling."));

        foods.add(new Food("Pasta", 6000, "images/pasta.jpg",
                "Creamy pasta with a rich sauce."));

        foods.add(new Food("Shawarma", 4500, "images/shawarma.jpg",
                "Chicken shawarma with fresh vegetables."));

        foods.add(new Food("French Fries", 2500, "images/fries.jpg",
                "Golden and crispy French fries."));

        foods.add(new Food("Chicken Nuggets", 5500, "images/nuggets.jpg",
                "Crispy chicken nuggets."));
    }

    private void showPage(JPanel page) {
        setContentPane(page);
        revalidate();
        repaint();
    }

    private JPanel base() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(pale);
        return p;
    }

    private JPanel header(String text, String actionText, Runnable action) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(purple);
        p.setBorder(new EmptyBorder(12, 14, 12, 14));

        JLabel title = new JLabel(text);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 19));

        p.add(title, BorderLayout.WEST);

        if (actionText != null) {
            JButton b = smallButton(actionText);
            b.addActionListener(e -> action.run());
            p.add(b, BorderLayout.EAST);
        }

        return p;
    }

    private JButton button(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setForeground(Color.WHITE);
        b.setBackground(purple);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(10, 16, 10, 16));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return b;
    }

    private JButton smallButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Arial", Font.BOLD, 12));
        b.setForeground(purple);
        b.setBackground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(7, 10, 7, 10));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return b;
    }

    private JLabel heading(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Arial", Font.BOLD, 22));
        l.setForeground(purple);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);

        return l;
    }

    private JTextField field() {
        JTextField f = new JTextField();
        f.setFont(new Font("Arial", Font.PLAIN, 15));
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 195, 230)),
                new EmptyBorder(7, 9, 7, 9)));

        return f;
    }

    private JPasswordField passField() {
        JPasswordField f = new JPasswordField();
        f.setFont(new Font("Arial", Font.PLAIN, 15));
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 195, 230)),
                new EmptyBorder(7, 9, 7, 9)));

        return f;
    }

    private void addField(JPanel p, String text, JComponent f) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Arial", Font.BOLD, 13));
        l.setForeground(dark);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);

        f.setAlignmentX(Component.LEFT_ALIGNMENT);

        p.add(l);
        p.add(Box.createVerticalStrut(5));
        p.add(f);
        p.add(Box.createVerticalStrut(14));
    }

    // LOGIN PAGE

    private JPanel loginPage() {
        JPanel p = base();

        JPanel form = new JPanel();
        form.setBackground(pale);
        form.setBorder(new EmptyBorder(55, 28, 25, 28));
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("FOOD");
        logo.setOpaque(true);
        logo.setBackground(purple);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 18));
        logo.setBorder(new EmptyBorder(12, 25, 12, 25));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        form.add(Box.createVerticalStrut(25));
        form.add(logo);
        form.add(Box.createVerticalStrut(22));
        form.add(heading("Food Ordering"));

        JLabel sub = new JLabel("Order your favorite meals");
        sub.setForeground(dark);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        form.add(Box.createVerticalStrut(7));
        form.add(sub);
        form.add(Box.createVerticalStrut(35));

        JTextField email = field();
        JPasswordField password = passField();

        addField(form, "Email", email);
        addField(form, "Password", password);

        JButton login = button("Login");
        JButton create = smallButton("Create Account");

        login.setAlignmentX(Component.CENTER_ALIGNMENT);
        create.setAlignmentX(Component.CENTER_ALIGNMENT);

        form.add(login);
        form.add(Box.createVerticalStrut(12));
        form.add(create);

        login.addActionListener(e -> {
            String em = email.getText().trim();
            String pw = new String(password.getPassword());

            if (em.isEmpty() || pw.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter email and password.");
            } else {
                customerName = em.contains("@")
                        ? em.substring(0, em.indexOf("@")) : em;

                showPage(homePage());
            }
        });

        create.addActionListener(e -> showPage(registerPage()));

        p.add(form, BorderLayout.CENTER);

        return p;
    }

    // REGISTER PAGE

    private JPanel registerPage() {
        JPanel p = base();

        p.add(header("Create Account", "← Back",
                () -> showPage(loginPage())), BorderLayout.NORTH);

        JPanel form = new JPanel();
        form.setBackground(pale);
        form.setBorder(new EmptyBorder(28, 25, 25, 25));
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        JTextField name = field();
        JTextField email = field();

        JPasswordField password = passField();
        JPasswordField confirm = passField();

        addField(form, "Full Name", name);
        addField(form, "Email", email);
        addField(form, "Password", password);
        addField(form, "Confirm Password", confirm);

        JButton register = button("Register");
        register.setAlignmentX(Component.CENTER_ALIGNMENT);

        form.add(register);

        register.addActionListener(e -> {
            String pw = new String(password.getPassword());
            String cpw = new String(confirm.getPassword());

            if (name.getText().trim().isEmpty()
                    || email.getText().trim().isEmpty()
                    || pw.isEmpty() || cpw.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill in all fields.");

            } else if (!pw.equals(cpw)) {

                JOptionPane.showMessageDialog(this,
                        "Passwords do not match.");

            } else {
                customerName = name.getText().trim();

                JOptionPane.showMessageDialog(this,
                        "Account created successfully.");

                showPage(loginPage());
            }
        });

        p.add(form, BorderLayout.CENTER);

        return p;
    }

    // HOME PAGE

    private JPanel homePage() {
        JPanel p = base();

        p.add(header("Food Ordering", "Logout",
                () -> showPage(loginPage())), BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setBackground(pale);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("FOOD");
        logo.setOpaque(true);
        logo.setBackground(new Color(238, 229, 250));
        logo.setForeground(purple);
        logo.setFont(new Font("Arial", Font.BOLD, 30));
        logo.setBorder(new EmptyBorder(25, 35, 25, 35));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcome = heading("Welcome, " + customerName);

        JLabel subtitle = new JLabel("Fresh meals, easy ordering");
        subtitle.setForeground(dark);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton start = button("View Food Menu");
        start.setAlignmentX(Component.CENTER_ALIGNMENT);

        start.addActionListener(e -> showPage(menuPage()));

        center.add(Box.createVerticalGlue());
        center.add(logo);
        center.add(Box.createVerticalStrut(25));
        center.add(welcome);
        center.add(Box.createVerticalStrut(8));
        center.add(subtitle);
        center.add(Box.createVerticalStrut(30));
        center.add(start);
        center.add(Box.createVerticalGlue());

        p.add(center, BorderLayout.CENTER);

        return p;
    }

    // MENU PAGE

    private JPanel menuPage() {
        JPanel p = base();

        p.add(header("Food Menu", "🛒 " + cart.size(),
                () -> showPage(cartPage())), BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(0, 2, 9, 9));
        grid.setBackground(pale);
        grid.setBorder(new EmptyBorder(10, 9, 10, 9));

        for (Food food : foods) {
            JPanel card = new JPanel();
            card.setBackground(Color.WHITE);

            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(220, 210, 235)),
                    new EmptyBorder(6, 6, 6, 6)));

            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

            JLabel photo = new JLabel(
                    loadImage(food.imagePath, 155, 88));

            photo.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel name = new JLabel(food.name);
            name.setFont(new Font("Arial", Font.BOLD, 14));
            name.setForeground(dark);
            name.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel price = new JLabel(food.price + " IQD");
            price.setFont(new Font("Arial", Font.BOLD, 13));
            price.setForeground(purple);
            price.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton view = smallButton("View Details");
            view.setAlignmentX(Component.CENTER_ALIGNMENT);

            view.addActionListener(e -> {
                selectedFood = food;
                showPage(detailsPage());
            });

            card.add(photo);
            card.add(Box.createVerticalStrut(5));
            card.add(name);
            card.add(Box.createVerticalStrut(3));
            card.add(price);
            card.add(Box.createVerticalStrut(6));
            card.add(view);

            grid.add(card);
        }

        JScrollPane scroll = new JScrollPane(grid);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        p.add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new GridLayout(1, 2, 8, 0));
        bottom.setBackground(pale);
        bottom.setBorder(new EmptyBorder(8, 10, 10, 10));

        JButton home = smallButton("⌂ Home");
        JButton cartButton = button("🛒 Cart (" + cart.size() + ")");

        home.addActionListener(e -> showPage(homePage()));
        cartButton.addActionListener(e -> showPage(cartPage()));

        bottom.add(home);
        bottom.add(cartButton);

        p.add(bottom, BorderLayout.SOUTH);

        return p;
    }

    // DETAILS PAGE

    private JPanel detailsPage() {
        JPanel p = base();

        p.add(header("Meal Details", "← Back",
                () -> showPage(menuPage())), BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setBackground(pale);
        center.setBorder(new EmptyBorder(25, 22, 25, 22));
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel photo = new JLabel(
                loadImage(selectedFood.imagePath, 300, 190));

        photo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel name = heading(selectedFood.name);

        JLabel price = new JLabel(selectedFood.price + " IQD");
        price.setFont(new Font("Arial", Font.BOLD, 18));
        price.setForeground(purple);
        price.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextArea description = new JTextArea(
                selectedFood.description);

        description.setWrapStyleWord(true);
        description.setLineWrap(true);
        description.setEditable(false);
        description.setOpaque(false);
        description.setFont(new Font("Arial", Font.PLAIN, 14));
        description.setForeground(dark);

        JButton add = button("＋ Add To Cart");
        add.setAlignmentX(Component.CENTER_ALIGNMENT);

        add.addActionListener(e -> {
            cart.add(selectedFood);

            JOptionPane.showMessageDialog(this,
                    selectedFood.name + " added to cart.");

            showPage(menuPage());
        });

        center.add(photo);
        center.add(Box.createVerticalStrut(18));
        center.add(name);
        center.add(Box.createVerticalStrut(8));
        center.add(price);
        center.add(Box.createVerticalStrut(15));
        center.add(description);
        center.add(Box.createVerticalStrut(25));
        center.add(add);

        p.add(center, BorderLayout.CENTER);

        return p;
    }

    // CART PAGE

    private JPanel cartPage() {
        JPanel p = base();

        p.add(header("Shopping Cart", "← Menu",
                () -> showPage(menuPage())), BorderLayout.NORTH);

        JPanel items = new JPanel();
        items.setBackground(pale);
        items.setBorder(new EmptyBorder(12, 12, 12, 12));
        items.setLayout(new BoxLayout(items, BoxLayout.Y_AXIS));

        int total = 0;

        if (cart.isEmpty()) {
            JLabel empty = new JLabel("Your cart is empty.");
            empty.setFont(new Font("Arial", Font.BOLD, 16));
            empty.setForeground(dark);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);

            items.add(Box.createVerticalStrut(35));
            items.add(empty);

        } else {

            for (int i = 0; i < cart.size(); i++) {
                Food food = cart.get(i);

                total += food.price;

                JPanel row = new JPanel(new BorderLayout(8, 5));
                row.setBackground(Color.WHITE);
                row.setBorder(new EmptyBorder(9, 9, 9, 9));
                row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 62));

                JLabel label = new JLabel(
                        food.name + "  |  " + food.price + " IQD");

                label.setFont(new Font("Arial", Font.BOLD, 13));
                label.setForeground(dark);

                JButton remove = smallButton("×");

                final int index = i;

                remove.addActionListener(e -> {
                    cart.remove(index);
                    showPage(cartPage());
                });

                row.add(label, BorderLayout.CENTER);
                row.add(remove, BorderLayout.EAST);

                items.add(row);
                items.add(Box.createVerticalStrut(7));
            }
        }

        JScrollPane scroll = new JScrollPane(items);
        scroll.setBorder(null);

        p.add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(pale);
        bottom.setBorder(new EmptyBorder(10, 15, 15, 15));
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));

        JLabel totalLabel = new JLabel("Total: " + total + " IQD");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalLabel.setForeground(purple);
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel paymentLabel = new JLabel("Payment Method");
        paymentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JComboBox<String> payment = new JComboBox<>(
                new String[]{"Cash on Delivery", "Card Payment"});

        payment.setMaximumSize(new Dimension(260, 34));

        JButton confirm = button("Confirm Order  ✓");
        confirm.setAlignmentX(Component.CENTER_ALIGNMENT);
        confirm.setEnabled(!cart.isEmpty());

        JButton back = smallButton("Continue Shopping");
        back.setAlignmentX(Component.CENTER_ALIGNMENT);

        confirm.addActionListener(e -> {

            paymentMethod = payment.getSelectedItem().toString();

            if (paymentMethod.equals("Card Payment")) {

                showPage(cardPaymentPage());

            } else {

                showPage(confirmationPage());
            }
        });

        back.addActionListener(e -> showPage(menuPage()));

        bottom.add(totalLabel);
        bottom.add(Box.createVerticalStrut(10));
        bottom.add(paymentLabel);
        bottom.add(Box.createVerticalStrut(5));
        bottom.add(payment);
        bottom.add(Box.createVerticalStrut(12));
        bottom.add(confirm);
        bottom.add(Box.createVerticalStrut(8));
        bottom.add(back);

        p.add(bottom, BorderLayout.SOUTH);

        return p;
    }

    // CARD PAYMENT PAGE

    private JPanel cardPaymentPage() {
        JPanel p = base();

        p.add(header("Card Payment", "← Back",
                () -> showPage(cartPage())), BorderLayout.NORTH);

        JPanel form = new JPanel();
        form.setBackground(pale);
        form.setBorder(new EmptyBorder(25, 25, 25, 25));
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        JLabel title = heading("Payment Details");

        form.add(title);
        form.add(Box.createVerticalStrut(20));

        int total = 0;

        for (Food food : cart) {
            total += food.price;
        }

        JLabel amount = new JLabel(
                "Total Amount: " + total + " IQD");

        amount.setFont(new Font("Arial", Font.BOLD, 18));
        amount.setForeground(purple);
        amount.setAlignmentX(Component.CENTER_ALIGNMENT);

        form.add(amount);
        form.add(Box.createVerticalStrut(25));

        JTextField cardName = field();
        JTextField cardNumber = field();
        JTextField expiry = field();
        JPasswordField cvv = passField();

        addField(form, "Cardholder Name", cardName);
        addField(form, "Card Number (Demo Only)", cardNumber);
        addField(form, "Expiry Date (MM/YY)", expiry);
        addField(form, "CVV (Demo Only)", cvv);

        JLabel note = new JLabel(
                "Demo Payment - No Real Transaction");

        note.setForeground(dark);
        note.setAlignmentX(Component.CENTER_ALIGNMENT);

        form.add(note);
        form.add(Box.createVerticalStrut(20));

        JButton pay = button("Pay Now");
        pay.setAlignmentX(Component.CENTER_ALIGNMENT);

        pay.addActionListener(e -> {

            if (cardName.getText().trim().isEmpty()
                    || cardNumber.getText().trim().isEmpty()
                    || expiry.getText().trim().isEmpty()
                    || cvv.getPassword().length == 0) {

                JOptionPane.showMessageDialog(this,
                        "Please fill in all fields.");

            } else {

                paymentMethod = "Card Payment (Demo)";

                JOptionPane.showMessageDialog(this,
                        "Payment Successful!");

                showPage(confirmationPage());
            }
        });

        JButton cancel = smallButton("Cancel");
        cancel.setAlignmentX(Component.CENTER_ALIGNMENT);

        cancel.addActionListener(e -> showPage(cartPage()));

        form.add(pay);
        form.add(Box.createVerticalStrut(10));
        form.add(cancel);

        p.add(form, BorderLayout.CENTER);

        return p;
    }

    // CONFIRMATION PAGE

    private JPanel confirmationPage() {
        JPanel p = base();

        p.add(header("Order Confirmation", null, null),
                BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setBackground(pale);
        center.setBorder(new EmptyBorder(25, 20, 25, 20));
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        int total = 0;

        StringBuilder summary =
                new StringBuilder("<html><center>");

        for (Food food : cart) {
            total += food.price;

            summary.append(food.name)
                    .append(" - ")
                    .append(food.price)
                    .append(" IQD<br>");
        }

        summary.append("</center></html>");

        JLabel check = new JLabel("✓");
        check.setFont(new Font("Arial", Font.BOLD, 52));
        check.setForeground(purple);
        check.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel success = heading("Order Placed!");

        JLabel customer = new JLabel(
                "Customer: " + customerName);

        customer.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel items = new JLabel(summary.toString());
        items.setFont(new Font("Arial", Font.PLAIN, 13));
        items.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel amount = new JLabel(
                "Total: " + total + " IQD");

        amount.setFont(new Font("Arial", Font.BOLD, 17));
        amount.setForeground(purple);
        amount.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel payment = new JLabel(
                "Payment: " + paymentMethod);

        payment.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton finish = button("Finish");
        finish.setAlignmentX(Component.CENTER_ALIGNMENT);

        finish.addActionListener(e -> {
            cart.clear();
            showPage(homePage());
        });

        center.add(Box.createVerticalGlue());
        center.add(check);
        center.add(Box.createVerticalStrut(10));
        center.add(success);
        center.add(Box.createVerticalStrut(18));
        center.add(customer);
        center.add(Box.createVerticalStrut(15));
        center.add(items);
        center.add(Box.createVerticalStrut(15));
        center.add(amount);
        center.add(Box.createVerticalStrut(8));
        center.add(payment);
        center.add(Box.createVerticalStrut(25));
        center.add(finish);
        center.add(Box.createVerticalGlue());

        p.add(center, BorderLayout.CENTER);

        return p;
    }

    // LOAD FOOD IMAGES

    private ImageIcon loadImage(
            String path, int width, int height) {

        java.io.File file = new java.io.File(path);

        if (!file.exists()) {

            java.awt.image.BufferedImage blank =
                    new java.awt.image.BufferedImage(
                            width,
                            height,
                            java.awt.image.BufferedImage.TYPE_INT_RGB);

            Graphics2D g = blank.createGraphics();

            g.setColor(new Color(235, 228, 244));
            g.fillRect(0, 0, width, height);

            g.setColor(purple);
            g.drawString("Food Image", 12, height / 2);

            g.dispose();

            return new ImageIcon(blank);
        }

        ImageIcon original = new ImageIcon(path);

        Image scaled = original.getImage()
                .getScaledInstance(
                        width,
                        height,
                        Image.SCALE_SMOOTH);

        return new ImageIcon(scaled);
    }

    // FOOD CLASS

    private static class Food {

        String name;
        int price;
        String imagePath;
        String description;

        Food(String name, int price,
             String imagePath, String description) {

            this.name = name;
            this.price = price;
            this.imagePath = imagePath;
            this.description = description;
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Main app = new Main();
            app.setVisible(true);

        });
    }
}