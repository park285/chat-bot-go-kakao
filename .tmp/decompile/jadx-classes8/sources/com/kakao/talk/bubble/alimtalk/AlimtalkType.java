package com.kakao.talk.bubble.alimtalk;

import My0.o;
import Pm.j;
import Pm.k;
import Pm.q;
import Qy0.J;
import Sz0.t;
import android.content.Context;
import com.kakao.talk.bubble.alimtalk.AlimtalkType;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkContent;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo;
import com.kakao.talk.bubble.alimtalk.model.content.BasicContent;
import com.kakao.talk.bubble.alimtalk.model.content.UnknownContent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import ry0.AbstractC0820f;
import zf.Q;
import zf.p1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AlimtalkType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0087\u0081\u0002\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R!\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001f¨\u0006 "}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/AlimtalkType;", "", "", "type", "Ljava/lang/Class;", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent;", "itemClass", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Class;)V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "attachment", "LOm/f;", "getViewItem", "(Landroid/content/Context;Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)LOm/f;", "getMessage", "(Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)Ljava/lang/String;", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Ljava/lang/Class;", "getItemClass", "()Ljava/lang/Class;", "Companion", "BASIC", "UPDATE", "ILLEGAL", "OMIT", "LOCK", "HIDDEN", "HIDDEN_APPROVAL", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AlimtalkType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AlimtalkType[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final Class<? extends AlimtalkContent> itemClass;
    private final String type;
    public static final AlimtalkType BASIC = new AlimtalkType("BASIC", 0) { // from class: com.kakao.talk.bubble.alimtalk.AlimtalkType.a
        {
            Class<BasicContent> cls = BasicContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "basic";
        }

        @Override // com.kakao.talk.bubble.alimtalk.AlimtalkType
        public AbstractC0820f getViewItem(Context context, AlimtalkAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new Pm.e(context, attachment);
        }
    };
    public static final AlimtalkType UPDATE = new AlimtalkType("UPDATE", 1) { // from class: com.kakao.talk.bubble.alimtalk.AlimtalkType.g
        {
            Class<UnknownContent> cls = UnknownContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "update";
        }

        @Override // com.kakao.talk.bubble.alimtalk.AlimtalkType
        public AbstractC0820f getViewItem(Context context, AlimtalkAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new Pm.g(context, attachment);
        }
    };
    public static final AlimtalkType ILLEGAL = new AlimtalkType("ILLEGAL", 2) { // from class: com.kakao.talk.bubble.alimtalk.AlimtalkType.d
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "illegal";
        }

        @Override // com.kakao.talk.bubble.alimtalk.AlimtalkType
        public AbstractC0820f getViewItem(Context context, AlimtalkAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new Pm.g(context, attachment);
        }
    };
    public static final AlimtalkType OMIT = new AlimtalkType("OMIT", 3) { // from class: com.kakao.talk.bubble.alimtalk.AlimtalkType.f
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "omit";
        }

        @Override // com.kakao.talk.bubble.alimtalk.AlimtalkType
        public AbstractC0820f getViewItem(Context context, AlimtalkAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new Pm.g(context, attachment);
        }
    };
    public static final AlimtalkType LOCK = new AlimtalkType("LOCK", 4) { // from class: com.kakao.talk.bubble.alimtalk.AlimtalkType.e
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "lock";
        }

        @Override // com.kakao.talk.bubble.alimtalk.AlimtalkType
        public AbstractC0820f getViewItem(Context context, AlimtalkAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new q(context, attachment);
        }
    };
    public static final AlimtalkType HIDDEN = new AlimtalkType("HIDDEN", 5) { // from class: com.kakao.talk.bubble.alimtalk.AlimtalkType.b
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "hidden";
        }

        @Override // com.kakao.talk.bubble.alimtalk.AlimtalkType
        public AbstractC0820f getViewItem(Context context, AlimtalkAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new k(context, attachment);
        }
    };
    public static final AlimtalkType HIDDEN_APPROVAL = new AlimtalkType("HIDDEN_APPROVAL", 6) { // from class: com.kakao.talk.bubble.alimtalk.AlimtalkType.c
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "hiddenApproval";
        }

        @Override // com.kakao.talk.bubble.alimtalk.AlimtalkType
        public AbstractC0820f getViewItem(Context context, AlimtalkAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new j(context, attachment);
        }
    };

    /* JADX INFO: compiled from: AlimtalkType.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/AlimtalkType$Companion;", "", "<init>", "()V", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;", "info", "Lcom/kakao/talk/bubble/alimtalk/AlimtalkType;", "d", "(Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;)Lcom/kakao/talk/bubble/alimtalk/AlimtalkType;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "alimtalkAttachment", "LOm/f;", "c", "(Landroid/content/Context;Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)LOm/f;", "", "pc", "Lzf/Q;", "b", "(Z)Lzf/Q;", "Lkotlinx/serialization/KSerializer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "", "tagType", "e", "(Ljava/lang/String;)Lcom/kakao/talk/bubble/alimtalk/AlimtalkType;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: compiled from: AlimtalkType.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Q.values().length];
                try {
                    iArr[Q.ALIM_TALK_HIDDEN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Q.ALIM_TALK_HIDDEN_APPROVAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final /* synthetic */ KSerializer a() {
            return (KSerializer) AlimtalkType.$cachedSerializer$delegate.getValue();
        }

        public final Q b(boolean pc) {
            return (HU.f.a.d3() || HU.c.a.s()) ? !pc ? Q.ALIM_TALK_HIDDEN : (Qm.a.g.F() && HU.c.a.q()) ? Q.NONE : Q.ALIM_TALK_HIDDEN_APPROVAL : Q.NONE;
        }

        @JvmStatic
        public final AbstractC0820f c(Context context, AlimtalkAttachment alimtalkAttachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(alimtalkAttachment, "alimtalkAttachment");
            return d(alimtalkAttachment.getInfo()).getViewItem(context, alimtalkAttachment);
        }

        @JvmStatic
        public final AlimtalkType d(AlimtalkInfo info) {
            if (info != null) {
                if (info.getIsLock() && p1.a.J().isLocked() && info.o()) {
                    return AlimtalkType.LOCK;
                }
                int i = a.a[AlimtalkType.INSTANCE.b(info.n()).ordinal()];
                if (i == 1) {
                    return AlimtalkType.HIDDEN;
                }
                if (i == 2) {
                    return AlimtalkType.HIDDEN_APPROVAL;
                }
            }
            return e(info != null ? info.getType() : null);
        }

        public final AlimtalkType e(String tagType) {
            AlimtalkType alimtalkType;
            AlimtalkType[] alimtalkTypeArrValues = AlimtalkType.values();
            int length = alimtalkTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    alimtalkType = null;
                    break;
                }
                alimtalkType = alimtalkTypeArrValues[i];
                if (t.n(tagType, alimtalkType.getType())) {
                    break;
                }
                i++;
            }
            return alimtalkType == null ? AlimtalkType.UPDATE : alimtalkType;
        }

        public final KSerializer<AlimtalkType> serializer() {
            return a();
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ AlimtalkType[] $values() {
        return new AlimtalkType[]{BASIC, UPDATE, ILLEGAL, OMIT, LOCK, HIDDEN, HIDDEN_APPROVAL};
    }

    static {
        AlimtalkType[] alimtalkTypeArr$values = $values();
        $VALUES = alimtalkTypeArr$values;
        $ENTRIES = EnumEntriesKt.a(alimtalkTypeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: Km.c
            public final Object invoke() {
                return AlimtalkType._init_$_anonymous_();
            }
        });
    }

    public /* synthetic */ AlimtalkType(String str, int i, String str2, Class cls, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return J.c("com.kakao.talk.bubble.alimtalk.AlimtalkType", values());
    }

    public static EnumEntries<AlimtalkType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final AbstractC0820f getItem(Context context, AlimtalkAttachment alimtalkAttachment) {
        return INSTANCE.c(context, alimtalkAttachment);
    }

    @JvmStatic
    public static final AlimtalkType getType(AlimtalkInfo alimtalkInfo) {
        return INSTANCE.d(alimtalkInfo);
    }

    public static AlimtalkType valueOf(String str) {
        return (AlimtalkType) Enum.valueOf(AlimtalkType.class, str);
    }

    public static AlimtalkType[] values() {
        return (AlimtalkType[]) $VALUES.clone();
    }

    public final Class<? extends AlimtalkContent> getItemClass() {
        return this.itemClass;
    }

    public final String getMessage(AlimtalkAttachment attachment) {
        AlimtalkContent content;
        Intrinsics.j(attachment, "attachment");
        try {
            AlimtalkInfo info = attachment.getInfo();
            if ((info == null || info.p()) && this.itemClass != null && (content = attachment.getContent()) != null) {
                return content.d();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public abstract AbstractC0820f getViewItem(Context context, AlimtalkAttachment attachment);

    private AlimtalkType(String str, int i, String str2, Class cls) {
        this.type = str2;
        this.itemClass = cls;
    }

    public final String getType() {
        return this.type;
    }
}
