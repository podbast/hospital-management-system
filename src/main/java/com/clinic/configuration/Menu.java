package com.clinic.configuration;

import java.util.ArrayList;
import java.util.List;

public class Menu
{
    private String title;
    private List<MenuOption> options;

    public Menu()
    {
        options = new ArrayList<>();
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void addOption(MenuOption option) {
        options.add(option);
    }

    public void displayMenu() {
        System.out.println(title);
        for(MenuOption option : options)
            System.out.println(option.showDescription());
    }

    public void selectOption(int optionCode) {
        for(MenuOption option : options)
        {
            if(option.getOptionCode() == optionCode)
                option.executeOption();
        }
    }
}
