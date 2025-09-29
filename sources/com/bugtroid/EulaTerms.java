package com.bugtroid;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.preference.PreferenceManager;
/* loaded from: classes.dex */
public class EulaTerms {
    private String EULA_PREFIX = "eula_";
    private Activity mActivity;

    public EulaTerms(Activity context) {
        this.mActivity = context;
    }

    private PackageInfo getPackageInfo() {
        try {
            PackageInfo pi = this.mActivity.getPackageManager().getPackageInfo(this.mActivity.getPackageName(), 1);
            return pi;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void show() {
        PackageInfo versionInfo = getPackageInfo();
        final String eulaKey = String.valueOf(this.EULA_PREFIX) + versionInfo.versionCode;
        final SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this.mActivity);
        boolean hasBeenShown = prefs.getBoolean(eulaKey, false);
        if (!hasBeenShown) {
            String title = String.valueOf(this.mActivity.getString(R.string.app_name)) + " v" + versionInfo.versionName;
            String message = String.valueOf(this.mActivity.getString(R.string.updates)) + "\n\n" + this.mActivity.getString(R.string.use);
            AlertDialog.Builder builder = new AlertDialog.Builder(this.mActivity).setTitle(title).setMessage(message).setPositiveButton("Agree", new DialogInterface.OnClickListener() { // from class: com.bugtroid.EulaTerms.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    SharedPreferences.Editor editor = prefs.edit();
                    editor.putBoolean(eulaKey, true);
                    editor.commit();
                    dialogInterface.dismiss();
                }
            }).setNegativeButton("Decline", new DialogInterface.OnClickListener() { // from class: com.bugtroid.EulaTerms.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    EulaTerms.this.mActivity.finish();
                }
            });
            builder.create().show();
        }
    }
}
