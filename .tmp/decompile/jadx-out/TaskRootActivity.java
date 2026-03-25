package com.kakao.talk.activity;

import IZ.C13187a0;
import Tp.C19380a;
import Xd.y;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.kakao.talk.activity.TaskRootActivity;
import com.kakao.talk.application.migration.a;
import com.kakao.talk.widget.tab.SlidingTabLayout;
import com.raonsecure.common.constant.OPAuthnrVerifyType;
import com.raonsecure.oms.auth.q.oms_jb;
import eA.C28470a;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.ThreadMode;
import tA0.InterfaceC42752l;

/* JADX INFO: compiled from: TaskRootActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 '2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001(B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0013\u0010\u0006J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0006R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/kakao/talk/activity/TaskRootActivity;", "Lcom/kakao/talk/activity/d;", "LXd/y;", "LTp/a$b;", "Lcom/kakao/talk/application/migration/a;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "c5", "(Landroid/content/Intent;)V", "onDestroy", "onNewIntent", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "LeA/a;", "event", "onEvent", "(LeA/a;)V", "", "getStatusBarColor", "()I", "d5", "a5", "", "L", "Z", "firstStarted", "M", "bRun", "Ljava/lang/Runnable;", "N", "Ljava/lang/Runnable;", "autoFinishRunnable", "O", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskRootActivity extends d implements y, C19380a.b, com.kakao.talk.application.migration.a {

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final int f174171P = 8;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static boolean f174172Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static Intent f174173R;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    public boolean bRun;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    public boolean firstStarted = true;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    public final Runnable autoFinishRunnable = new Runnable() { // from class: Xd.L
        @Override // java.lang.Runnable
        public final void run() {
            TaskRootActivity.Z4(this.f122556C);
        }
    };

    /* JADX INFO: renamed from: com.kakao.talk.activity.TaskRootActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TaskRootActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u000bR$\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/kakao/talk/activity/TaskRootActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "d", "(Landroid/content/Context;)Landroid/content/Intent;", "forward", oms_jb.f259410s, "(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/Intent;", "", "clearTask", "c", "(Landroid/content/Context;Landroid/content/Intent;Z)Landroid/content/Intent;", "intent", "e", "value", "isCreated", "Z", "a", "()Z", "", "EXTRA_TASKROOT_SHUTDOWN", "Ljava/lang/String;", "forwardIntent", "Landroid/content/Intent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return TaskRootActivity.f174172Q;
        }

        @JvmStatic
        public final synchronized Intent b(Context context, Intent forward) {
            Intrinsics.j(forward, "forward");
            return c(context, forward, true);
        }

        @JvmStatic
        public final synchronized Intent c(Context context, Intent forward, boolean clearTask) {
            Intent intent;
            try {
                intent = new Intent(context, (Class<?>) TaskRootActivity.class);
                intent.setFlags(604045312);
                if (clearTask) {
                    intent.addFlags(32768);
                }
                if (!Intrinsics.e(intent.getComponent(), forward != null ? forward.getComponent() : null)) {
                    TaskRootActivity.f174173R = forward;
                    Intent intent2 = TaskRootActivity.f174173R;
                    if (intent2 != null) {
                        intent2.addFlags(OPAuthnrVerifyType.VERIFYTYPE_PATTERN_PRIV);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return intent;
        }

        @JvmStatic
        public final Intent d(Context context) {
            Intrinsics.j(context, "context");
            Intent intent = new Intent(context, (Class<?>) TaskRootActivity.class);
            intent.setFlags(880902144);
            intent.putExtra("EXTRA_TASKROOT_SHUTDOWN", true);
            return intent;
        }

        @JvmStatic
        public final synchronized Intent e(Context context, Intent intent) {
            Intrinsics.j(intent, "intent");
            if (!a()) {
                intent = b(context, intent);
            }
            return intent;
        }

        public Companion() {
        }
    }

    public static final void Z4(TaskRootActivity taskRootActivity) {
        if (taskRootActivity.isFinishing()) {
            return;
        }
        taskRootActivity.finish();
    }

    private final synchronized void c5(Intent intent) {
        if (com.kakao.talk.application.b.f182754a.x()) {
            return;
        }
        if (intent.getBooleanExtra("EXTRA_TASKROOT_SHUTDOWN", false)) {
            finish();
            return;
        }
        if (b5(this)) {
            return;
        }
        if (f174173R == null) {
            if ((intent.getFlags() & 1048576) != 0) {
                this.bRun = true;
            }
            finish();
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            Intent intent2 = f174173R;
            Bundle extras2 = intent2 != null ? intent2.getExtras() : null;
            if (extras2 != null) {
                extras.putAll(extras2);
            }
            Intent intent3 = f174173R;
            if (intent3 != null) {
                intent3.putExtras(extras);
            }
        }
        try {
            try {
                Intent intent4 = f174173R;
                if (intent4 != null) {
                    intent4.addFlags(OPAuthnrVerifyType.VERIFYTYPE_PATTERN_PRIV);
                    startActivity(intent4);
                }
            } catch (Exception unused) {
                finish();
            }
        } finally {
            f174173R = null;
        }
    }

    public final void a5() {
        C13187a0.f41878a.H().removeCallbacks(this.autoFinishRunnable);
    }

    public boolean b5(Activity activity) {
        return a.C4524a.a(this, activity);
    }

    public final void d5() {
        C13187a0 c13187a0 = C13187a0.f41878a;
        c13187a0.H().removeCallbacks(this.autoFinishRunnable);
        c13187a0.H().postDelayed(this.autoFinishRunnable, 1000L);
    }

    @Override // com.kakao.talk.activity.d
    public int getStatusBarColor() {
        return SlidingTabLayout.DEFAULT_BOTTOM_BORDER_COLOR;
    }

    @Override // com.kakao.talk.activity.d, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        f174172Q = true;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        c5(intent);
    }

    @Override // com.kakao.talk.activity.d, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        f174172Q = false;
        if (this.bRun) {
            startActivity(SplashActivity.INSTANCE.c());
        }
        super.onDestroy();
    }

    @InterfaceC42752l(threadMode = ThreadMode.MAIN)
    public final void onEvent(C28470a event) {
        Intrinsics.j(event, "event");
        if (event.getType() == 1) {
            finish();
        }
    }

    @Override // com.kakao.talk.activity.d, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.j(intent, "intent");
        super.onNewIntent(intent);
        this.firstStarted = true;
        c5(intent);
    }

    @Override // com.kakao.talk.activity.d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        a5();
        this.firstStarted = false;
    }

    @Override // com.kakao.talk.activity.d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.firstStarted) {
            d5();
        } else {
            finish();
        }
    }
}
