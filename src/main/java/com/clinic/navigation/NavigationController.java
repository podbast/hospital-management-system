package com.clinic.navigation;

import com.clinic.configuration.MenuConfiguration;
import com.clinic.configuration.Menu;

import java.util.*;

public class NavigationController {

    boolean running = true;

    private final Scanner scanner;
    private Menu currentMenu;
    private final Stack<Menu> menuStack;

    public NavigationController(
            Scanner scanner,
            MenuConfiguration menuConfiguration
    )
    {
        this.menuStack = new Stack<>();
        this.scanner = scanner;
        this.currentMenu = menuConfiguration.createMainMenu(this);
    }

    public void start()
    {
        while(running)
        {
            currentMenu.displayMenu();

            int optionCode = scanner.nextInt();
            scanner.nextLine();

            currentMenu.selectOption(optionCode);
        }
    }

    public void navigateTo(Menu menu)
    {
        menuStack.push(currentMenu);
        this.currentMenu = menu;
    }

    public void goBack()
    {
        currentMenu = menuStack.peek();
        menuStack.pop();
    }

    public void quitProgram()
    {
        this.running = false;
    }
}
