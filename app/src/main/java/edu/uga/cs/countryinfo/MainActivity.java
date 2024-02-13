package edu.uga.cs.countryinfo;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Spinner;

public class MainActivity extends AppCompatActivity {
    //Define two variables to be used as keys for passing information from Main Activity to Child Activity
    //using Intent.
    public static final String Intent_Country_Name = "Country_Name";
    public static final String Intent_Button_Pressed = "Identify_pressed_button";
    private static final String DEBUG_TAG = "Countries";
    //Define spinner, buttons and String variables, to be used for fetching data from
    //the UI components of activity_main.xml.
    private Spinner spinner_Country;
    private Button button_Overview;
    private Button button_Details;
    private int spinner_Pos;
    private String Country_name;
    private String Button_Pressed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Log.d(DEBUG_TAG, "MainActivity.onCreate(): savedInstanceState: " + savedInstanceState );

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Obtain references to UI objects and store them in variables declared above.
        spinner_Country = findViewById(R.id.spinner_Country);
        button_Overview = findViewById(R.id.button_Overview);
        button_Details = findViewById(R.id.button_Details);

        //Function for fetching country selected by user from the Spinner control.
        spinner_Country.setOnItemSelectedListener( new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id ) {
                Country_name = (String) parent.getItemAtPosition(pos);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        } );

        //Function for handling case where User presses Overview button.
        button_Overview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button_Pressed = "Overview";
                Intent intent_Overview = new Intent( v.getContext(), ChildActivity.class );
                //Pass information about which country was selected and which button was
                //pressed to the ChildActivity.
                intent_Overview.putExtra(Intent_Country_Name, Country_name);
                intent_Overview.putExtra(Intent_Button_Pressed, Button_Pressed);
                v.getContext().startActivity( intent_Overview );
            }
        });

        //Function for handling case where User presses Details button.
        button_Details.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v2) {
                Button_Pressed = "Details";
                Intent intent_Details = new Intent( v2.getContext(), ChildActivity.class );
                //Pass information about which country was selected and which button was
                //pressed to the ChildActivity.
                intent_Details.putExtra(Intent_Country_Name, Country_name);
                intent_Details.putExtra(Intent_Button_Pressed, Button_Pressed);
                v2.getContext().startActivity( intent_Details );
            }
        });
    }
}
