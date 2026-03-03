package com.example.menunavigasi;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

public abstract class PagerAdapter extends FragmentStatePagerAdapter {
    int numTab;


    public PagerAdapter(@NonNull FragmentManager fm) {
        super(fm);
    }
}