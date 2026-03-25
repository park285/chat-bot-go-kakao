package Rm;

import Ry0.C1118q;
import android.content.Context;
import com.kakao.talk.bubble.alimtalk.AlimtalkType;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.LeverageInfo;
import com.kakao.talk.bubble.leverage.model.content.CarouselContent;
import com.kakao.talk.bubble.leverage.model.content.CommerceContent;
import com.kakao.talk.bubble.leverage.model.content.FeedContent;
import com.kakao.talk.bubble.leverage.model.content.ListContent;
import com.kakao.talk.bubble.leverage.model.content.MelonListContent;
import com.kakao.talk.bubble.leverage.model.content.MelonMusicContent;
import com.kakao.talk.bubble.leverage.model.content.MusicContent;
import com.kakao.talk.bubble.leverage.model.content.NotiContent;
import com.kakao.talk.bubble.leverage.model.content.ProfileContent;
import com.kakao.talk.bubble.leverage.model.content.TalkMusicContent;
import com.kakao.talk.bubble.leverage.model.content.UnknownContent;
import com.kakao.talk.bubble.leverage.view.content.f;
import com.kakao.talk.bubble.leverage.view.content.t;
import com.kakao.talk.bubble.leverage.view.content.u;
import com.kakao.talk.bubble.leverage.view.content.v;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import zf.Q;
import zf.p1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LeverageType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\u0081\u0002\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001eB#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R!\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cj\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0¨\u00061"}, d2 = {"LRm/a;", "", "", "type", "Ljava/lang/Class;", "Lcom/kakao/talk/bubble/leverage/model/Content;", "itemClass", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Class;)V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "attachment", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "getViewItem$app_realRelease", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)Lcom/kakao/talk/bubble/leverage/view/content/n;", "getViewItem", "leverageAttachment", "", "isValidItem", "(Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)Z", "getMessage", "(Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)Ljava/lang/String;", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Ljava/lang/Class;", "getItemClass", "()Ljava/lang/Class;", "Companion", "f", "FEED", "LIST", "PROFILE", "MUSIC", "COMMERCE", "CAROUSEL", "MELONMUSIC", "MELONLIST", "TALKMUSIC", "NOTI", "UPDATE", "ILLEGAL", "OMIT", "LOCK", "COVER_AGE", "ALIM_TALK_HIDDEN", "ALIM_TALK_HIDDEN_APPROVAL", "HIDDEN", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final Class<? extends Content> itemClass;
    private final String type;
    public static final a FEED = new a("FEED", 0) { // from class: Rm.a.g
        {
            Class<FeedContent> cls = FeedContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "feed";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.j(context, attachment);
        }
    };
    public static final a LIST = new a("LIST", 1) { // from class: Rm.a.j
        {
            Class<ListContent> cls = ListContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "list";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.o(context, attachment);
        }
    };
    public static final a PROFILE = new a("PROFILE", 2) { // from class: Rm.a.q
        {
            Class<ProfileContent> cls = ProfileContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "profile";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new u(context, attachment);
        }
    };
    public static final a MUSIC = new a("MUSIC", 3) { // from class: Rm.a.n
        {
            Class<MusicContent> cls = MusicContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "music";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.s(context, attachment);
        }
    };
    public static final a COMMERCE = new a("COMMERCE", 4) { // from class: Rm.a.d
        {
            Class<CommerceContent> cls = CommerceContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "commerce";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.g(context, attachment);
        }
    };
    public static final a CAROUSEL = new a("CAROUSEL", 5) { // from class: Rm.a.c
        {
            Class<CarouselContent> cls = CarouselContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "carousel";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new f(context, attachment);
        }
    };
    public static final a MELONMUSIC = new a("MELONMUSIC", 6) { // from class: Rm.a.m
        {
            Class<MelonMusicContent> cls = MelonMusicContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "melonmusic";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.r(context, attachment);
        }
    };
    public static final a MELONLIST = new a("MELONLIST", 7) { // from class: Rm.a.l
        {
            Class<MelonListContent> cls = MelonListContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "melonlist";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.q(context, attachment);
        }
    };
    public static final a TALKMUSIC = new a("TALKMUSIC", 8) { // from class: Rm.a.r
        {
            Class<TalkMusicContent> cls = TalkMusicContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "talkmusic";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new v(context, attachment);
        }
    };
    public static final a NOTI = new a("NOTI", 9) { // from class: Rm.a.o
        {
            Class<NotiContent> cls = NotiContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "noti";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new t(context, attachment);
        }
    };
    public static final a UPDATE = new a("UPDATE", 10) { // from class: Rm.a.s
        {
            Class<UnknownContent> cls = UnknownContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "update";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.i(context, attachment);
        }
    };
    public static final a ILLEGAL = new a("ILLEGAL", 11) { // from class: Rm.a.i
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "illegal";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.i(context, attachment);
        }
    };
    public static final a OMIT = new a("OMIT", 12) { // from class: Rm.a.p
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "omit";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.i(context, attachment);
        }
    };
    public static final a LOCK = new a("LOCK", 13) { // from class: Rm.a.k
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "lock";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.p(context, attachment);
        }
    };
    public static final a COVER_AGE = new a("COVER_AGE", 14) { // from class: Rm.a.e
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "cover_age";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.h(context, attachment);
        }
    };
    public static final a ALIM_TALK_HIDDEN = new a("ALIM_TALK_HIDDEN", 15) { // from class: Rm.a.a
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "hidden";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.m(context, attachment);
        }
    };
    public static final a ALIM_TALK_HIDDEN_APPROVAL = new a("ALIM_TALK_HIDDEN_APPROVAL", 16) { // from class: Rm.a.b
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "hiddenApproval";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.l(context, attachment);
        }
    };
    public static final a HIDDEN = new a("HIDDEN", 17) { // from class: Rm.a.h
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "hiddenLeverage";
        }

        @Override // Rm.a
        public com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.leverage.view.content.k(context, attachment);
        }
    };

    /* JADX INFO: renamed from: Rm.a$f, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LeverageType.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"LRm/a$f;", "", "<init>", "()V", "", "tagType", "Ljava/lang/Class;", "Lcom/kakao/talk/bubble/leverage/model/Content;", "a", "(Ljava/lang/String;)Ljava/lang/Class;", "Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "leverageInfo", "LRm/a;", "d", "(Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;)LRm/a;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "e", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;)LRm/a;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "b", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)Lcom/kakao/talk/bubble/leverage/view/content/n;", "", "pc", "isAlimTalk", "Lzf/Q;", "c", "(ZZ)Lzf/Q;", "g", "(ZZ)Z", "f", "(Ljava/lang/String;)LRm/a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: Rm.a$f$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LeverageType.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0135a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Q.values().length];
                try {
                    iArr[Q.HIDDEN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Q.ALIM_TALK_HIDDEN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Q.ALIM_TALK_HIDDEN_APPROVAL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Class<? extends Content> a(String tagType) {
            return f(tagType).getItemClass();
        }

        @JvmStatic
        public final com.kakao.talk.bubble.leverage.view.content.n b(Context context, LeverageAttachment leverageAttachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(leverageAttachment, "leverageAttachment");
            return d(leverageAttachment.getLeverageInfo()).getViewItem$app_realRelease(context, leverageAttachment);
        }

        public final Q c(boolean pc, boolean isAlimTalk) {
            return (HU.f.a.d3() || HU.c.a.s()) ? isAlimTalk ? AlimtalkType.INSTANCE.b(pc) : pc ? Q.NONE : Q.HIDDEN : Q.NONE;
        }

        @JvmStatic
        public final a d(LeverageInfo leverageInfo) {
            if (leverageInfo != null) {
                if (leverageInfo.M() && p1.a.J().isLocked() && C1118q.k(leverageInfo)) {
                    return a.LOCK;
                }
                if (leverageInfo.y() && p1.a.H().isNeedCover() && C1118q.k(leverageInfo)) {
                    return a.COVER_AGE;
                }
                int i = C0135a.a[a.INSTANCE.c(leverageInfo.Q(), leverageInfo.A()).ordinal()];
                if (i == 1) {
                    return a.HIDDEN;
                }
                if (i == 2) {
                    return a.ALIM_TALK_HIDDEN;
                }
                if (i == 3) {
                    return a.ALIM_TALK_HIDDEN_APPROVAL;
                }
            }
            return f(leverageInfo != null ? leverageInfo.getSubType() : null);
        }

        @JvmStatic
        public final a e(PlusLeverageInfo leverageInfo) {
            return f(leverageInfo != null ? leverageInfo.getSubType() : null);
        }

        public final a f(String tagType) {
            a aVar;
            a[] aVarArrValues = a.values();
            int length = aVarArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    aVar = null;
                    break;
                }
                aVar = aVarArrValues[i];
                if (iy0.s.J(tagType, aVar.getType(), true)) {
                    break;
                }
                i++;
            }
            return aVar == null ? a.UPDATE : aVar;
        }

        public final boolean g(boolean pc, boolean isAlimTalk) {
            return c(pc, isAlimTalk) != Q.NONE;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ a[] $values() {
        return new a[]{FEED, LIST, PROFILE, MUSIC, COMMERCE, CAROUSEL, MELONMUSIC, MELONLIST, TALKMUSIC, NOTI, UPDATE, ILLEGAL, OMIT, LOCK, COVER_AGE, ALIM_TALK_HIDDEN, ALIM_TALK_HIDDEN_APPROVAL, HIDDEN};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        INSTANCE = new Companion(null);
    }

    public /* synthetic */ a(String str, int i2, String str2, Class cls, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, cls);
    }

    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final com.kakao.talk.bubble.leverage.view.content.n getItem(Context context, LeverageAttachment leverageAttachment) {
        return INSTANCE.b(context, leverageAttachment);
    }

    @JvmStatic
    public static final a getType(LeverageInfo leverageInfo) {
        return INSTANCE.d(leverageInfo);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final Class<? extends Content> getItemClass() {
        return this.itemClass;
    }

    public final String getMessage(LeverageAttachment leverageAttachment) {
        Content contentC;
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        try {
            LeverageInfo leverageInfoD = leverageAttachment.getLeverageInfo();
            if (leverageInfoD != null && leverageInfoD.T() && this.itemClass != null && (contentC = leverageAttachment.getContent()) != null) {
                return contentC.d();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public abstract com.kakao.talk.bubble.leverage.view.content.n getViewItem$app_realRelease(Context context, LeverageAttachment attachment);

    public final boolean isValidItem(LeverageAttachment leverageAttachment) {
        Content contentC;
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        try {
            LeverageInfo leverageInfoD = leverageAttachment.getLeverageInfo();
            if (leverageInfoD != null && leverageInfoD.T() && this.itemClass != null && (contentC = leverageAttachment.getContent()) != null) {
                return contentC.e();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private a(String str, int i2, String str2, Class cls) {
        this.type = str2;
        this.itemClass = cls;
    }

    @JvmStatic
    public static final a getType(PlusLeverageInfo plusLeverageInfo) {
        return INSTANCE.e(plusLeverageInfo);
    }

    public final String getType() {
        return this.type;
    }
}
