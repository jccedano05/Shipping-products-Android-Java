package com.jccedano.shipping.ui.shipment.form;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ShipmentFormPagerAdapter extends FragmentStateAdapter {

    private final Fragment[] fragments;

    public ShipmentFormPagerAdapter(@NonNull FragmentActivity fa) {
        super(fa);
        fragments = new Fragment[]{
                new OriginFragment(),
                new DestinationFragment(),
                new PackageFragment()
        };
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return fragments[position];
    }

    @Override
    public int getItemCount() {
        return fragments.length;
    }

    public Fragment getFragment(int position) {
        return fragments[position];
    }
}
