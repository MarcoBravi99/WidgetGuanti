package de.marco.widgetguanti;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.widget.RemoteViews;

public class MediaWidget extends AppWidgetProvider {
    private static final String PAUSE = "de.marco.widgetguanti.PAUSE";
    private static final String NEXT = "de.marco.widgetguanti.NEXT";

    @Override
    public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget);
        views.setOnClickPendingIntent(R.id.pausa, intent(context, PAUSE));
        views.setOnClickPendingIntent(R.id.avanti, intent(context, NEXT));
        manager.updateAppWidget(ids, views);
    }

    private PendingIntent intent(Context context, String action) {
        Intent i = new Intent(context, MediaWidget.class).setAction(action);
        return PendingIntent.getBroadcast(context, 0, i,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (PAUSE.equals(intent.getAction())) {
            press(context, KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE);
        } else if (NEXT.equals(intent.getAction())) {
            press(context, KeyEvent.KEYCODE_MEDIA_NEXT);
        }
    }

    private void press(Context context, int key) {
        AudioManager audio = (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
        audio.dispatchMediaKeyEvent(new KeyEvent(KeyEvent.ACTION_DOWN, key));
        audio.dispatchMediaKeyEvent(new KeyEvent(KeyEvent.ACTION_UP, key));
    }
}
