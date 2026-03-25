package ry0;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.kakao.talk.util.IntentUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Fp.E, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionSharingShortcut.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LFp/E;", "LFp/D;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Landroid/content/Context;", "context", "i", "(Landroid/content/Context;)Landroid/content/Intent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0641E extends C0640D {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0641E(Intent intent) {
        super(intent, 0, 2, null);
        Intrinsics.j(intent, "intent");
    }

    @Override // ry0.AbstractC0671k
    public Intent i(Context context) {
        Intrinsics.j(context, "context");
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return null;
        }
        long j = extras.getLong("key_chatroom_id", 0L);
        if (j != 0) {
            return IntentUtils.a.h(context, getIntent(), j);
        }
        return null;
    }
}
