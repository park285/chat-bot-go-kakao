package rn;

import android.app.Activity;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import com.kakao.talk.db.model.chatlog.v;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchViewItemFactory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR0\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lrn/u;", "", "<init>", "()V", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Landroid/app/Activity;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "Ljava/util/HashMap;", "Lcom/kakao/talk/db/model/chatlog/v$a;", "Lrn/u$q;", "Lkotlin/collections/HashMap;", "b", "Ljava/util/HashMap;", "constructorMap", "q", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u {
    public static final u a = new u();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final HashMap<v.a, q> constructorMap = kotlin.collections.w.l(new Pair[]{TuplesKt.a(v.a.LIST, new h()), TuplesKt.a(v.a.IMAGE, new i()), TuplesKt.a(v.a.VCLIP, new j()), TuplesKt.a(v.a.MEDIA, new k()), TuplesKt.a(v.a.SIMPLE, new l()), TuplesKt.a(v.a.WEATHER, new m()), TuplesKt.a(v.a.BRAND, new n()), TuplesKt.a(v.a.RANK, new o()), TuplesKt.a(v.a.LUCKY, new p()), TuplesKt.a(v.a.MOVIE, new a()), TuplesKt.a(v.a.SPORTS, new b()), TuplesKt.a(v.a.MUSIC, new c()), TuplesKt.a(v.a.VOTE, new d()), TuplesKt.a(v.a.GAME, new e()), TuplesKt.a(v.a.OPENGAME, new f()), TuplesKt.a(v.a.DEFAULT, new g())});
    public static final int c = 8;

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$a", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new rn.l(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$b", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new w(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$c", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new rn.o(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$d", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new y(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$e", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new rn.d(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$f", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new rn.d(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$g", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new rn.b(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$h", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new rn.f(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$i", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new rn.e(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$j", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new x(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$k", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class k implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new rn.i(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$l", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class l implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new v(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$m", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class m implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new z(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$n", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class n implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new rn.a(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$o", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class o implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new rn.p(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"rn/u$p", "Lrn/u$q;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class p implements q {
        @Override // rn.u.q
        public t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(attachment, "attachment");
            return new rn.h(activity, attachment, chatLog);
        }
    }

    /* JADX INFO: compiled from: SearchViewItemFactory.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lrn/u$q;", "", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lrn/t;", "a", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)Lrn/t;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface q {
        t a(Activity activity, ShareMessageAttachment attachment, com.kakao.talk.db.model.chatlog.c chatLog);
    }

    public final t a(ShareMessageAttachment attachment, Activity activity, com.kakao.talk.db.model.chatlog.c chatLog) {
        t tVarA;
        Intrinsics.j(attachment, "attachment");
        Intrinsics.j(activity, "activity");
        q qVar = constructorMap.get(attachment.k());
        return (qVar == null || (tVarA = qVar.a(activity, attachment, chatLog)) == null) ? new rn.b(activity, attachment, chatLog) : tVarA;
    }
}
