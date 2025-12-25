package com.snehaprojects.pspclloadcalculator;

import static java.lang.Math.ceil;
import static java.lang.String.format;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
// insert textbox
import android.text.Editable;
import android.text.TextWatcher;


import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.snehaprojects.pspclloadcalculator.databinding.FragmentSecondBinding;

import java.util.Locale;

public class SecondFragment extends Fragment {

    private FragmentSecondBinding binding;
    private AdView mAdView;


    //insertion box lp
    private LinearLayout containerLayout;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentSecondBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    public void onViewCreated(@NonNull View view,@Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.buttonSecond.setOnClickListener(v ->
                NavHostFragment.findNavController(SecondFragment.this)
                        .navigate(R.id.action_SecondFragment_to_ThirdFragment)
        );

        EditText ll = view.findViewById(R.id.ld_lp);
        EditText acp = view.findViewById(R.id.ld_ac);
        EditText ldp = view.findViewById(R.id.ld_load1);
        TextView lp = view.findViewById(R.id.et_lp);
        TextView fp = view.findViewById(R.id.et_fp);
        TextView ws = view.findViewById(R.id.et_ws);
        TextView ps = view.findViewById(R.id.et_ps);
        TextView hp = view.findViewById(R.id.et_motor);
        TextView ps2 = view.findViewById(R.id.et_ps2);
        TextView acn = view.findViewById(R.id.et_ac);
        TextView ldn = view.findViewById(R.id.et_load1);
        TextView btn = view.findViewById(R.id.btn_estimate);
        TextView result = view.findViewById(R.id.tv_total_load);
        Button incLp = view.findViewById(R.id.inc_lp);
        Button decLp = view.findViewById(R.id.dec_lp);
        Button incFp = view.findViewById(R.id.inc_fp);
        Button decFp = view.findViewById(R.id.dec_fp);
        Button incWs = view.findViewById(R.id.inc_ws);
        Button decWs = view.findViewById(R.id.dec_ws);
        Button incPs = view.findViewById(R.id.inc_ps);
        Button decPs = view.findViewById(R.id.dec_ps);
        Button incPs2 = view.findViewById(R.id.inc_ps2);
        Button decPs2 =view.findViewById(R.id.dec_ps2);

        Button incAc2 = view.findViewById(R.id.inc_ac);
        Button decAc2 = view.findViewById(R.id.dec_ac);

        Button decMotor = view.findViewById(R.id.dec_motor);
        Button incMotor = view.findViewById(R.id.inc_motor);

        Button decMotor2 = view.findViewById(R.id.dec_load1);
        Button incMotor2 = view.findViewById(R.id.inc_load1);
        //insert box lp
        containerLayout = view.findViewById(R.id.containerLayout);
        Button insertButton = view.findViewById(R.id.insertButton);



        // Step 1 - Create an AdView and set the adUnitId.

        mAdView  = view.findViewById(R.id.adView);


        if (ll.getText().toString().isEmpty()) {
            ll.setText(R.string.def_lp);
        }
        lp.setText(R.string.def_lpn);
        fp.setText(R.string.def_fpn);
        ws.setText(R.string.def_wsn);
        ps.setText(R.string.def_psn);
        hp.setText(R.string.def_hp);
        ps2.setText(R.string.def_ldn);
        if (acp.getText().toString().isEmpty()) {
            acp.setText(R.string.def_acp);
        }
        acn.setText(R.string.def_acn);
        if (ldp.getText().toString().isEmpty()) {
            ldp.setText(R.string.def_ldp);
        }
        ldn.setText(R.string.def_ldn);


        incLp.setOnClickListener(v -> {
            int n1 = Integer.parseInt(lp.getText().toString()) + 1;
            lp.setText(format(Locale.US, "%d", n1));

        });
        decLp.setOnClickListener(v -> {
            int n2 = Integer.parseInt(lp.getText().toString());
            if (n2 > 0) {
                n2 = n2 - 1;
            }
            lp.setText(format(Locale.US, "%d", n2));
        });
        incFp.setOnClickListener(v -> {
            int n3 = Integer.parseInt(fp.getText().toString()) + 1;
            fp.setText(format(Locale.US, "%d", n3));
        });
        decFp.setOnClickListener(v -> {
            int n4 = Integer.parseInt(fp.getText().toString());
            if (n4 > 0) {
                n4 = n4 - 1;
            }
            fp.setText(format(Locale.US, "%d", n4));
        });
        incWs.setOnClickListener(v -> {
            int n5 = Integer.parseInt(ws.getText().toString()) + 1;
            ws.setText(format(Locale.US, "%d", n5));
        });
        decWs.setOnClickListener(v -> {
            int n6 = Integer.parseInt(ws.getText().toString());
            if (n6 > 0) {
                n6 = n6 - 1;
            }
            ws.setText(format(Locale.US, "%d", n6));
        });
        incPs.setOnClickListener(v -> {
            int n7 = Integer.parseInt(ps.getText().toString()) + 1;
            ps.setText(format(Locale.US, "%d", n7));
        });
        decPs.setOnClickListener(v -> {
            int n8 = Integer.parseInt(ps.getText().toString());
            if (n8 > 0) {
                n8 = n8 - 1;
            }
            ps.setText(format(Locale.US, "%d", n8));
        });
        incPs2.setOnClickListener(v -> {
            int n13 = Integer.parseInt(ps2.getText().toString()) + 1;
            ps2.setText(format(Locale.US, "%d", n13));
        });
        decPs2.setOnClickListener(v -> {
            int n14 = Integer.parseInt(ps2.getText().toString());
            if (n14 > 0) {
                n14 = n14 - 1;
            }
            ps2.setText(format(Locale.US, "%d", n14));
        });

        incAc2.setOnClickListener(v -> {
            int n17 = Integer.parseInt(acn.getText().toString()) + 1;
            acn.setText(format(Locale.US, "%d", n17));
        });
        decAc2.setOnClickListener(v -> {
            int n18 = Integer.parseInt(acn.getText().toString());
            if (n18 > 0) {
                n18 = n18 - 1;
            }
            acn.setText(format(Locale.US, "%d", n18));
        });
        incMotor.setOnClickListener(v -> {
            double n19 = Double.parseDouble(hp.getText().toString()) + 0.50;
            hp.setText(format(Locale.US, "%s", n19));
        });
        decMotor.setOnClickListener(v -> {
            double n20 = Double.parseDouble(hp.getText().toString());
            if (n20 > 0) {
                n20 = n20 - 0.50;
            }
            hp.setText(format(Locale.US, "%s", n20));
        });
        incMotor2.setOnClickListener(v -> {
            int n21 = Integer.parseInt(ldn.getText().toString()) + 1;
            ldn.setText(format(Locale.US, "%d", n21));
        });
        decMotor2.setOnClickListener(v -> {
            int n22 = Integer.parseInt(ldn.getText().toString());
            if (n22 > 0) {
                n22 = n22 - 1;
            }
            ldn.setText(format(Locale.US, "%d", n22));
        });
        Button reset= view.findViewById(R.id.btn_reset_lc);
        reset.setOnClickListener(v -> {
            ll.setText(R.string.def_lp);acp.setText(R.string.def_acp);ldp.setText(R.string.def_ldp);lp.setText("0");fp.setText("0");ws.setText("0");ps.setText("0");ps2.setText("0");acn.setText("0");hp.setText("0");
        });
        Spinner sp2 = view.findViewById(R.id.spn_lan);
        sp2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, final int position, long id) {
                btn.setOnClickListener(v -> {
                    if (ll.getText().toString().isEmpty()) {
                        ll.setText(R.string.def_lp);
                    }
                    if (acp.getText().toString().isEmpty()) {
                        acp.setText(R.string.def_acp);
                    }
                    if (ldp.getText().toString().isEmpty()) {
                        ldp.setText(R.string.def_ldp);
                    }
                    if (ldp.getText().toString().equals(".")) {
                        ldp.setText("0");
                    }
                    double a, al, b, c, d, f, g, h, i, j, k, l, m;

                    a = Double.parseDouble(lp.getText().toString());
                    al = Double.parseDouble(ll.getText().toString());
                    b = Double.parseDouble(fp.getText().toString());
                    c = Double.parseDouble(ws.getText().toString());
                    d = Double.parseDouble(ps.getText().toString());
                    f = Double.parseDouble(hp.getText().toString());
                    g = Double.parseDouble(ps2.getText().toString());
                    h = Double.parseDouble(acp.getText().toString());
                    i = Double.parseDouble(acn.getText().toString());
                    j = Double.parseDouble(ldp.getText().toString());
                    k = Double.parseDouble(ldn.getText().toString());


                    switch (position) {
                        case 1:

                            l = ((al * a) + (60 * b) + (60 * ceil(c / 3)) + (1000 * ceil(d / 2)) + (f * 746) + (6000 * ceil(g / 2)) + (h * i) + (j * k)) / 1000;
                            result.setText(format(Locale.US, "%s", l));


                            break;
                        case 0:
                        default:
                            m = ((al * ceil(a / 2)) + (60 * ceil(b / 3)) + (60 * ceil(c / 4)) + (1000 * ceil(d / 4)) + (f * 746) + (6000 * ceil(g / 2)) + (h * ceil(i / 2)) + (j * k)) / 1000;
                            result.setText(format(Locale.US, "%s", m));
                            break;
                    }


                });
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        loadBanner();

        //insert box lp
        insertButton.setOnClickListener(v -> createInputFields());

    }

    //step 2
    private void loadBanner() {
       //create an ad request
        AdRequest adRequest = new AdRequest.Builder().build();
        // Determine the adaptive ad size.

        // Step 4 - Set the adaptive ad size on the ad view.

        // Step 5 - Start loading the ad in the background.
        mAdView.loadAd(adRequest);
        //record events
        mAdView.setAdListener(new AdListener()
        {
            @Override
            public void onAdLoaded() {
                Log.d("TAG", "Ad loaded successfully");
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError adError) {
                Log.e("TAG", "Ad failed to load: " + adError.toString());
            }
        });
    }
    private void createInputFields() {

        // Create EditText for item rate
        EditText rateEditText = new EditText(requireActivity());
        rateEditText.setHint("Item Rate");

        // Create EditText for quantity
        EditText quantityEditText = new EditText(requireActivity());
        quantityEditText.setHint("Quantity");

        // Create TextView for amount
        TextView amountTextView = new TextView(requireActivity());

        // Create a new "Insert" button
        Button newInsertButton = new Button(requireActivity());
        newInsertButton.setText("Insert");
        newInsertButton.setOnClickListener(v -> createInputFields()); // Repeat the process

        // Set LayoutParameter EditText (example)
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        rateEditText.setLayoutParams(params);
        quantityEditText.setLayoutParams(params);

        // Set visibility (optional but good practice)
        rateEditText.setVisibility(View.VISIBLE);
        quantityEditText.setVisibility(View.VISIBLE);
        amountTextView.setVisibility(View.VISIBLE);
        newInsertButton.setVisibility(View.VISIBLE);


        // Add views to a LinearLayout
        LinearLayout rowLayout = new LinearLayout(requireActivity());
        rowLayout.setOrientation(LinearLayout.HORIZONTAL);
        rowLayout.addView(rateEditText);
        rowLayout.addView(quantityEditText);
        rowLayout.addView(amountTextView);

        // Add the row and the new "Insert" button to the container
        containerLayout.addView(rowLayout);
        containerLayout.addView(newInsertButton);

        // Calculate and display amount when rate or quantity changes
        rateEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateAmount(rateEditText, quantityEditText, amountTextView);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        quantityEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateAmount(rateEditText, quantityEditText, amountTextView);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void calculateAmount(EditText rateEditText, EditText quantityEditText, TextView amountTextView) {
        try {
            double rate = Double.parseDouble(rateEditText.getText().toString());int quantity = Integer.parseInt(quantityEditText.getText().toString());
            double amount = rate * quantity;
            amountTextView.setText("Amount: " + amount);
        } catch (NumberFormatException e) {
            amountTextView.setText("Amount: "); // Clear amount if input is invalid
        }
    }



        @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }


}