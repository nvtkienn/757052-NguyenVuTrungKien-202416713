package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.exception.LimitExceededException;
import javax.swing.*;
import java.awt.*;

public class MediaStore extends JPanel {
    private Media media;
    private Cart cart; 

    public MediaStore(Media media, Cart cart){
        this.media = media;
        this.cart = cart;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 20));
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel cost = new JLabel(media.getCost() + " $");
        cost.setAlignmentX(CENTER_ALIGNMENT);

        JPanel container = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JButton addBtn = new JButton("Add to cart");
        addBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    cart.addMedia(media);
                    JOptionPane.showMessageDialog(null, media.getTitle() + " has been added to cart");       
                } catch (LimitExceededException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Cart is full", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        container.add(addBtn);

        if (media instanceof Playable) {
            JButton playBtn = new JButton("Play");
            playBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        ((Playable) media).play();
                        
                        JDialog playDialog = new JDialog();
                        playDialog.setTitle("Playing Media");
                        playDialog.setSize(300, 200);
                        playDialog.setLayout(new FlowLayout());
                        playDialog.add(new JLabel("Playing: " + media.getTitle()));
                        playDialog.setVisible(true);
                        
                    } catch (PlayerException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Illegal Media Length", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });
            container.add(playBtn);
        }

        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);

        this.setBorder(BorderFactory.createLineBorder(Color.black));
    }
    public static void main(String[] args) {
        Cart cart = new Cart();

        Media dvd = new DigitalVideoDisc(
                "The Lion King",
                "Animation",
                "Roger Allers",
                87,
                19.95f
        );
MediaStore store = new MediaStore(dvd, cart);
        JFrame frame = new JFrame("Media Store Demo");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(store);
        frame.setVisible(true);
    }
}