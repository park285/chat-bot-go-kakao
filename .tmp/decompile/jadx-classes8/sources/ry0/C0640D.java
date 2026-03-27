package ry0;

import D2.c;
import android.content.Intent;
import android.net.Uri;
import com.kakao.talk.application.App;
import com.kakao.talk.connection.exception.ConnectValidationException;
import com.kakao.talk.util.IntentUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Fp.D, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionSendable.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LFp/D;", "LFp/k;", "Landroid/content/Intent;", "intent", "", "maxSize", "<init>", "(Landroid/content/Intent;I)V", "", "action", "", "p", "(Ljava/lang/String;)V", "e", "I", "getMaxSize", "()I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C0640D extends AbstractC0671k {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int maxSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0640D(Intent intent, int i) throws ConnectValidationException {
        super(intent);
        Intrinsics.j(intent, "intent");
        this.maxSize = i;
        String action = intent.getAction();
        if (action == null) {
            throw new ConnectValidationException(2132019379);
        }
        if (IntentUtils.a.g0(intent)) {
            throw new ConnectValidationException(2132019376);
        }
        p(action);
    }

    public final void p(String action) throws ConnectValidationException {
        if (Intrinsics.e(action, "android.intent.action.SEND_MULTIPLE") && h().hasExtra("android.intent.extra.STREAM")) {
            if (h().getType() == null) {
                throw new ConnectValidationException(2132019379);
            }
            ArrayList arrayListB = c.b(h(), "android.intent.extra.STREAM", Uri.class);
            if (arrayListB == null || arrayListB.size() <= this.maxSize) {
                return;
            }
            String string = App.I.a().getString(2132019402, Integer.valueOf(this.maxSize));
            Intrinsics.i(string, "getString(...)");
            throw new ConnectValidationException(string);
        }
    }

    public /* synthetic */ C0640D(Intent intent, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(intent, (i2 & 2) != 0 ? 30 : i);
    }
}
