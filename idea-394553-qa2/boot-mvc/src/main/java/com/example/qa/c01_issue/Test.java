package com.example.qa.c01_issue;

import org.springframework.ui.ModelMap;

public class Test {

    void test0(ModelMap model){
        final String s = "sdsd";
        // Target B
        test1("ksjdks");
        // Target A
        model.addAttribute("test", null);
    }

    private void test1(String s){}
}
