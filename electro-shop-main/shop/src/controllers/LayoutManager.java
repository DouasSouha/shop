package controllers;

public class LayoutManager {
    private static LayoutController mainController;

    public static void setMainController(LayoutController controller) {
        mainController = controller;
    }

    public static LayoutController getMainController() {
        return mainController;
    }
}
