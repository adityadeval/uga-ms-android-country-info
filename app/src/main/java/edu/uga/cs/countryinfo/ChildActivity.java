package edu.uga.cs.countryinfo;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import java.io.InputStream;

public class ChildActivity extends AppCompatActivity {
    private static final String DEBUG_TAG = "CountryInfo_Child";
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        Log.d(DEBUG_TAG, "ChildActivity.onCreate(): savedInstanceState: " + savedInstanceState );
        //Declaring ImageView and TextView variables.
        ImageView imageView;
        TextView textView_Country;

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_child);

        //Obtain references to the UI objects of XML file.
        imageView = findViewById( R.id.imageView );
        textView_Country = findViewById( R.id.textView_Country);

        Intent intent = getIntent();
        //Receive information about which country was selected and which button was
        //pressed from the Parent Activity which called current Child Activity.
        String Chosen_Country = intent.getStringExtra(MainActivity.Intent_Country_Name);
        String Chosen_Button = intent.getStringExtra(MainActivity.Intent_Button_Pressed);

        //Switch case statement handles all combinations of country values and the 2 button values,
        // which could be selected by the user.
        switch (Chosen_Country) {
            case "Greece" :
                //textView_Country.setText("Greece" + "Chosen button is :" + Chosen_Button);
                if (Chosen_Button.equals("Overview"))  {
                    //Display image of Greece by setting value of Image View equal to the image
                    // present in drawable folder.
                    imageView.setImageResource(R.drawable.greece_overview);
                    //Below try catch block fetches data from relevant text file
                    //present in the RAW directory and displays it using the Text View.
                    try{
                        Resources res = getResources();
                        InputStream ip_stream = res.openRawResource( R.raw.greece_overview );
                        byte[] txt_data = new byte[ ip_stream.available() ];
                        ip_stream.read( txt_data );
                        textView_Country.setText( new String(txt_data) );
                    } catch (Exception e) {
                        textView_Country.setText( "Error: can't show info text." );
                    }
                } else if (Chosen_Button.equals("Details")) {
                    //Display a different image of Greece by setting value of Image View equal to the image
                    // present in drawable folder.
                    imageView.setImageResource(R.drawable.greece_details);
                    //Below try catch block fetches data from relevant text file
                    //present in the RAW directory and displays it using the Text View.
                    try{
                        Resources res = getResources();
                        InputStream ip_stream = res.openRawResource( R.raw.greece_details );
                        byte[] txt_data = new byte[ ip_stream.available() ];
                        ip_stream.read( txt_data );
                        textView_Country.setText( new String(txt_data) );
                    } catch (Exception e) {
                        textView_Country.setText( "Error: can't show info text." );
                    }
                }
                break;

            case "Sweden" :
                //textView_Country.setText("Sweden" + "Chosen button is :" + Chosen_Button);
                if (Chosen_Button.equals("Overview"))  {
                    imageView.setImageResource(R.drawable.sweden_overview);
                    try{
                        Resources res = getResources();
                        InputStream ip_stream = res.openRawResource( R.raw.sweden_overview );
                        byte[] txt_data = new byte[ ip_stream.available() ];
                        ip_stream.read( txt_data );
                        textView_Country.setText( new String(txt_data) );
                    } catch (Exception e) {
                        textView_Country.setText( "Error: can't show info text." );
                    }
                    //textView_Country.setText( "Sweden & Overview" );
                } else if (Chosen_Button.equals("Details")) {
                    imageView.setImageResource(R.drawable.sweden_details);
                    try{
                        Resources res = getResources();
                        InputStream ip_stream = res.openRawResource( R.raw.sweden_details );
                        byte[] txt_data = new byte[ ip_stream.available() ];
                        ip_stream.read( txt_data );
                        textView_Country.setText( new String(txt_data) );
                    } catch (Exception e) {
                        textView_Country.setText( "Error: can't show info text." );
                    }
                    //textView_Country.setText( "Sweden & Details" );
                }
                break;

            case "India" :
                //textView_Country.setText("India" + "Chosen button is :" + Chosen_Button);
                if (Chosen_Button.equals("Overview"))  {
                    imageView.setImageResource(R.drawable.india_overview);
                    try{
                        Resources res = getResources();
                        InputStream ip_stream = res.openRawResource( R.raw.india_overview );
                        byte[] txt_data = new byte[ ip_stream.available() ];
                        ip_stream.read( txt_data );
                        textView_Country.setText( new String(txt_data) );
                    } catch (Exception e) {
                        textView_Country.setText( "Error: can't show info text." );
                    }
                    //textView_Country.setText( "India & Overview" );
                } else if (Chosen_Button.equals("Details")) {
                    imageView.setImageResource(R.drawable.india_details);
                    try{
                        Resources res = getResources();
                        InputStream ip_stream = res.openRawResource( R.raw.india_details );
                        byte[] txt_data = new byte[ ip_stream.available() ];
                        ip_stream.read( txt_data );
                        textView_Country.setText( new String(txt_data) );
                    } catch (Exception e) {
                        textView_Country.setText( "Error: can't show info text." );
                    }
                    //textView_Country.setText( "India & Details" );
                }
                break;

            case "Netherlands" :
                //textView_Country.setText("Netherlands" + "Chosen button is :" + Chosen_Button);
                if (Chosen_Button.equals("Overview"))  {
                    imageView.setImageResource(R.drawable.netherlands_overview);
                    try{
                        Resources res = getResources();
                        InputStream ip_stream = res.openRawResource( R.raw.netherlands_overview );
                        byte[] txt_data = new byte[ ip_stream.available() ];
                        ip_stream.read( txt_data );
                        textView_Country.setText( new String(txt_data) );
                    } catch (Exception e) {
                        textView_Country.setText( "Error: can't show info text." );
                    }
                    //textView_Country.setText( "Netherlands & Overview" );
                } else if (Chosen_Button.equals("Details")) {
                    //textView_Country.setText( "Netherlands & Details" );
                    imageView.setImageResource(R.drawable.netherlands_details);
                    try{
                        Resources res = getResources();
                        InputStream ip_stream = res.openRawResource( R.raw.netherlands_details );
                        byte[] txt_data = new byte[ ip_stream.available() ];
                        ip_stream.read( txt_data );
                        textView_Country.setText( new String(txt_data) );
                    } catch (Exception e) {
                        textView_Country.setText( "Error: can't show info text." );
                    }
                }
                break;

            case "Japan" :
                //textView_Country.setText("Japan" + "Chosen button is :" + Chosen_Button);
                if (Chosen_Button.equals("Overview"))  {
                    //textView_Country.setText( "Japan & Overview" );
                    imageView.setImageResource(R.drawable.japan_overview);
                    try{
                        Resources res = getResources();
                        InputStream ip_stream = res.openRawResource( R.raw.japan_overview );
                        byte[] txt_data = new byte[ ip_stream.available() ];
                        ip_stream.read( txt_data );
                        textView_Country.setText( new String(txt_data) );
                    } catch (Exception e) {
                        textView_Country.setText( "Error: can't show info text." );
                    }
                } else if (Chosen_Button.equals("Details")) {
                    //textView_Country.setText( "Japan & Details" );
                    imageView.setImageResource(R.drawable.japan_details);
                    try{
                        Resources res = getResources();
                        InputStream ip_stream = res.openRawResource( R.raw.japan_details );
                        byte[] txt_data = new byte[ ip_stream.available() ];
                        ip_stream.read( txt_data );
                        textView_Country.setText( new String(txt_data) );
                    } catch (Exception e) {
                        textView_Country.setText( "Error: can't show info text." );
                    }
                }
                break;

            default:
                textView_Country.setText( "Chosen country is empty!" );
        }

    }
}