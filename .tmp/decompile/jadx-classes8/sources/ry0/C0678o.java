package ry0;

import IZ.e1;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.util.IntentUtils;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Fp.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionDirectShare.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"LFp/o;", "LFp/D;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Landroid/content/Context;", "context", "i", "(Landroid/content/Context;)Landroid/content/Intent;", "f", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0678o extends C0640D {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Fp.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ConnectionDirectShare.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LFp/o$a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "a", "(Landroid/content/Intent;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Intent intent) {
            Bundle extras;
            if (intent == null || (extras = intent.getExtras()) == null) {
                return false;
            }
            return extras.getBoolean("key_from_direct_share");
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0678o(Intent intent) {
        super(intent, 0, 2, null);
        Intrinsics.j(intent, "intent");
    }

    @Override // ry0.AbstractC0671k
    public Intent i(Context context) {
        Intrinsics.j(context, "context");
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int i = extras.getInt("key_type");
            if (i == 0) {
                Friend friendB = e1.a.b(extras.getLong("key_id"));
                if (friendB != null) {
                    return IntentUtils.a.i(context, getIntent(), friendB.getId(), friendB.getUserType(), EnumC2843a.NormalDirect);
                }
            } else if (i == 1) {
                long j = extras.getLong("key_id", 0L);
                if (j != 0) {
                    return IntentUtils.a.h(context, getIntent(), j);
                }
            }
        }
        return null;
    }
}
