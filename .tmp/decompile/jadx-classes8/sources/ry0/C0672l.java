package ry0;

import HU.f;
import HU.h;
import Wj.i;
import android.content.Context;
import android.content.Intent;
import com.kakao.talk.activity.main.MainActivity;
import com.kakao.talk.activity.main.MainFragment;
import com.kakao.talk.activity.main.d;
import com.kakao.talk.activity.qrcode.QRMainActivity;
import com.kakao.talk.activity.setting.AlertSettingsActivity;
import com.kakao.talk.activity.setting.DoNotDisturbSettingsActivity;
import com.kakao.talk.util.IntentUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.C3093Z;
import ry0.EnumC1925a;

/* JADX INFO: renamed from: Fp.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionAppShortcuts.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"LFp/l;", "LFp/k;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Landroid/content/Context;", "context", "i", "(Landroid/content/Context;)Landroid/content/Intent;", "e", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0672l extends AbstractC0671k {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Fp.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ConnectionAppShortcuts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LFp/l$a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "a", "(Landroid/content/Intent;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Intent intent) {
            Intrinsics.j(intent, "intent");
            return Intrinsics.e(intent.getAction(), "com.kakao.talk.appshortcuts.LAUNCH");
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0672l(Intent intent) {
        super(intent);
        Intrinsics.j(intent, "intent");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ry0.AbstractC0671k
    public Intent i(Context context) {
        Context context2;
        Intrinsics.j(context, "context");
        String dataString = getIntent().getDataString();
        if (h.a.G() && dataString != null) {
            switch (dataString.hashCode()) {
                case -1272533063:
                    context2 = context;
                    if (dataString.equals("doNotDisturbSetting")) {
                        EnumC1925a.S044.action(3).h();
                        if (f.a.y2()) {
                            Intent intent = new Intent(context2, (Class<?>) DoNotDisturbSettingsActivity.class);
                            intent.addFlags(65536);
                            return intent;
                        }
                        C3093Z.g(2132017880, 1, null, 0L, 12, null);
                        Intent intent2 = new Intent(context2, (Class<?>) AlertSettingsActivity.class);
                        intent2.addFlags(65536);
                        intent2.putExtra("key", context2.getString(2132026333));
                        return intent2;
                    }
                    break;
                case -906336856:
                    context2 = context;
                    if (dataString.equals("search")) {
                        EnumC1925a.S044.action(1).h();
                        MainFragment.V0.c();
                        return MainActivity.a.d(MainActivity.W, context2, IntentUtils.D(context2, d.a.k().getType(), "n"), false, (String) null, 12, (Object) null);
                    }
                    break;
                case -638455886:
                    context2 = context;
                    if (dataString.equals("memoChat")) {
                        EnumC1925a.S044.action(2).h();
                        return IntentUtils.b.a.n(context2);
                    }
                    break;
                case 1006291793:
                    if (dataString.equals("codeScanner")) {
                        EnumC1925a.S044.action(5).h();
                        return QRMainActivity.a.b(QRMainActivity.T, context, "a", (Wj.d) null, (i) null, false, 28, (Object) null);
                    }
                    context2 = context;
                    break;
                default:
                    context2 = context;
                    break;
            }
        } else {
            context2 = context;
        }
        return MainActivity.a.d(MainActivity.W, context2, (Intent) null, false, (String) null, 14, (Object) null);
    }
}
