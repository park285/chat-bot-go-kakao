package ry0;

import HU.h;
import android.content.Context;
import android.content.Intent;
import com.kakao.talk.activity.TaskRootActivity;
import com.kakao.talk.activity.chatroom.ChatRoomEnterOptionActivity;
import com.kakao.talk.log.noncrash.NoSuchOpenLinkChatsException;
import com.kakao.talk.openlink.db.model.OpenLink;
import com.kakao.talk.util.IntentUtils;
import hN.q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mf.O3;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.C3093Z;
import yM.t;

/* JADX INFO: renamed from: Fp.F, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionShortCut.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\u001aB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"LFp/F;", "LFp/k;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Landroid/content/Context;", "context", "i", "(Landroid/content/Context;)Landroid/content/Intent;", "", "e", "Ljava/lang/String;", "title", "", "f", "[J", "userIds", "", "g", "Z", "voip", "", "h", "J", "chatRoomId", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0642F extends AbstractC0671k {
    public static final int j = 8;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String title;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long[] userIds;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean voip;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final long chatRoomId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0642F(Intent intent) {
        super(intent);
        Intrinsics.j(intent, "intent");
        this.chatRoomId = intent.getLongExtra("chatRoomId", 0L);
        this.title = intent.getStringExtra("title");
        long longExtra = intent.getLongExtra("userId", 0L);
        if (longExtra > 0) {
            this.userIds = new long[]{longExtra};
        }
        this.voip = intent.getBooleanExtra("voip", false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.log.noncrash.NoSuchOpenLinkChatsException */
    @Override // ry0.AbstractC0671k
    public Intent i(Context context) {
        Intent intentE;
        Intrinsics.j(context, "context");
        if (!h.a.G()) {
            return null;
        }
        try {
            Intent intent = super.getIntent();
            boolean booleanExtra = intent.getBooleanExtra("com.kakao.talk.use.openlink.home", false);
            C2730t c2730tL0 = C2603J0.INSTANCE.j().l0(this.chatRoomId);
            if (booleanExtra && c2730tL0 != null && O3.r(c2730tL0)) {
                OpenLink openLinkC = q.y().c(c2730tL0.getLinkId());
                if (openLinkC == null || (intentE = TaskRootActivity.O.e(context, t.M().chatListIntent(context, openLinkC.x()))) == null) {
                    throw new NoSuchOpenLinkChatsException();
                }
                return intentE;
            }
            if (booleanExtra && c2730tL0 == null) {
                throw new NoSuchOpenLinkChatsException();
            }
            if (c2730tL0 == null) {
                throw new NullPointerException();
            }
            if (c2730tL0.W1()) {
                return TaskRootActivity.O.e(context, ChatRoomEnterOptionActivity.a.b(ChatRoomEnterOptionActivity.Q, context, c2730tL0.getId(), (Long) null, 4, (Object) null));
            }
            Intent intentD = IntentUtils.b.a.d(context, this.chatRoomId, this.userIds, intent);
            Intrinsics.g(intentD.putExtra("title", this.title));
            return intentD;
        } catch (NullPointerException unused) {
            C3093Z.g(2132021296, 0, null, 0L, 14, null);
            return null;
        } catch (NoSuchOpenLinkChatsException unused2) {
            C3093Z.g(2132021295, 0, null, 0L, 14, null);
            return null;
        }
    }
}
