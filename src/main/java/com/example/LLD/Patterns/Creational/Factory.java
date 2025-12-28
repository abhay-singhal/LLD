package com.example.LLD.Patterns.Creational;
public class Factory {
    public static void main(String[] args) {
        Dialog d = new HtmlDialog();
        d.renderM();
    }

    public interface Button{
        void render();
        void onCLick();
    }
    public static class HtmlB implements Button{

        @Override
        public void render() {
            System.out.println("HTML rendr");
            onCLick();
        }

        @Override
        public void onCLick() {
            System.out.println("HTML Hello");
        }
    }
    public class WindowsB implements Button{

        @Override
        public void render() {
            System.out.println("WindowsB rendr");
            onCLick();
        }

        @Override
        public void onCLick() {
            System.out.println("WindowsB Hello");
        }
    }

    public static abstract class Dialog{

        public void renderM() {
            Button button = createButton();
            button.render();
        }

        public abstract Button createButton();
    }

    public static class HtmlDialog extends Dialog{
        @Override
        public Button createButton() {
            return new HtmlB();
        }
    }

}
