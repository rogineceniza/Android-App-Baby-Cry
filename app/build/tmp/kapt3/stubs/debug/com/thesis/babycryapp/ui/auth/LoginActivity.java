package com.thesis.babycryapp.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Scope;
import com.google.api.services.drive.DriveScopes;
import com.thesis.babycryapp.R;
import com.thesis.babycryapp.data.remote.GoogleDriveHelper;
import com.thesis.babycryapp.databinding.ActivityLoginBinding;
import com.thesis.babycryapp.ui.main.MainActivity;
import com.thesis.babycryapp.worker.UploadWorker;
import dagger.hilt.android.AndroidEntryPoint;
import timber.log.Timber;
import javax.inject.Inject;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\u0012\u0010\u0018\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0012H\u0002J\b\u0010\u001c\u001a\u00020\u0012H\u0002J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/thesis/babycryapp/ui/auth/LoginActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/thesis/babycryapp/databinding/ActivityLoginBinding;", "driveHelper", "Lcom/thesis/babycryapp/data/remote/GoogleDriveHelper;", "getDriveHelper", "()Lcom/thesis/babycryapp/data/remote/GoogleDriveHelper;", "setDriveHelper", "(Lcom/thesis/babycryapp/data/remote/GoogleDriveHelper;)V", "googleSignInClient", "Lcom/google/android/gms/auth/api/signin/GoogleSignInClient;", "signInLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "handleSignInSuccess", "", "account", "Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", "hasRequiredScopes", "", "navigateToMain", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupGoogleSignIn", "setupUI", "showError", "message", "", "app_debug"})
public final class LoginActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.thesis.babycryapp.databinding.ActivityLoginBinding binding;
    private com.google.android.gms.auth.api.signin.GoogleSignInClient googleSignInClient;
    @javax.inject.Inject()
    public com.thesis.babycryapp.data.remote.GoogleDriveHelper driveHelper;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<android.content.Intent> signInLauncher = null;
    
    public LoginActivity() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.thesis.babycryapp.data.remote.GoogleDriveHelper getDriveHelper() {
        return null;
    }
    
    public final void setDriveHelper(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.remote.GoogleDriveHelper p0) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupGoogleSignIn() {
    }
    
    private final void setupUI() {
    }
    
    private final void handleSignInSuccess(com.google.android.gms.auth.api.signin.GoogleSignInAccount account) {
    }
    
    private final boolean hasRequiredScopes(com.google.android.gms.auth.api.signin.GoogleSignInAccount account) {
        return false;
    }
    
    private final void navigateToMain() {
    }
    
    private final void showError(java.lang.String message) {
    }
}