package com.kakao.talk.db.model.chatlog.tchmeta;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.J;
import Qy0.T0;
import Ry0.e;
import Ry0.w;
import com.kakao.talk.db.model.chatlog.tchmeta.TchChatLogMeta;
import cs.H;
import iy0.s;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: TchChatLogMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b*\b\u0017\u0018\u0000 D2\u00020\u0001:\u0003*#DB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006BQ\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0002\u0010\u0015J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u0000¢\u0006\u0004\b!\u0010\"R(\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b)\u0010\u0003\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010\u0003\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u00101\u0012\u0004\b6\u0010\u0003\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b7\u0010$\u0012\u0004\b:\u0010\u0003\u001a\u0004\b8\u0010&\"\u0004\b9\u0010(R(\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010;\u0012\u0004\b@\u0010\u0003\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R(\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b<\u00101\u0012\u0004\bC\u0010\u0003\u001a\u0004\bA\u00103\"\u0004\bB\u00105¨\u0006E"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta;", "", "<init>", "()V", "Lcs/H;", "tchChatLogMetaEntity", "(Lcs/H;)V", "", "seen0", "", "chatLogId", "Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$b;", "type", "", "serviceId", "messageId", "", "needRefresh", "jsonString", "LQy0/T0;", "serializationConstructorMarker", "(IJLcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$b;Ljava/lang/String;JZLjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "c", "()Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta;", "other", "e", "(Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta;)V", "a", "J", "getChatLogId", "()J", "setChatLogId", "(J)V", "getChatLogId$annotations", "b", "Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$b;", "getType", "()Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$b;", "setType", "(Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$b;)V", "getType$annotations", "Ljava/lang/String;", "getServiceId", "()Ljava/lang/String;", "setServiceId", "(Ljava/lang/String;)V", "getServiceId$annotations", "d", "getMessageId", "setMessageId", "getMessageId$annotations", "Z", "f", "()Z", "setNeedRefresh", "(Z)V", "getNeedRefresh$annotations", "getJsonString", "setJsonString", "getJsonString$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class TchChatLogMeta {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    @JvmField
    public static final KSerializer<Object>[] h = {null, J.c("com.kakao.talk.db.model.chatlog.tchmeta.TchChatLogMeta.Type", b.values()), null, null, null, null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public long chatLogId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public b type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String serviceId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long messageId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean needRefresh;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String jsonString;

    /* JADX INFO: compiled from: TchChatLogMeta.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<TchChatLogMeta> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TchChatLogMeta.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$b;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "NONE", "QUIZ", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final b NONE = new b("NONE", 0);
        public static final b QUIZ = new b("QUIZ", 1);

        /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.tchmeta.TchChatLogMeta$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TchChatLogMeta.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$b$a;", "", "<init>", "()V", "", "type", "Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$b;", "a", "(Ljava/lang/String;)Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b a(String type) {
                Object next;
                Intrinsics.j(type, "type");
                Iterator it = b.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (s.J(type, ((b) next).name(), true)) {
                        break;
                    }
                }
                b bVar = (b) next;
                return bVar == null ? b.NONE : bVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ b[] $values() {
            return new b[]{NONE, QUIZ};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
            INSTANCE = new Companion(null);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: TchChatLogMeta.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.QUIZ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public /* synthetic */ TchChatLogMeta(int i, long j, b bVar, String str, long j2, boolean z, String str2, T0 t0) {
        if ((i & 1) == 0) {
            this.chatLogId = 0L;
        } else {
            this.chatLogId = j;
        }
        if ((i & 2) == 0) {
            this.type = b.NONE;
        } else {
            this.type = bVar;
        }
        if ((i & 4) == 0) {
            this.serviceId = "";
        } else {
            this.serviceId = str;
        }
        if ((i & 8) == 0) {
            this.messageId = 0L;
        } else {
            this.messageId = j2;
        }
        if ((i & 16) == 0) {
            this.needRefresh = true;
        } else {
            this.needRefresh = z;
        }
        if ((i & 32) == 0) {
            this.jsonString = "";
        } else {
            this.jsonString = str2;
        }
    }

    public static final Unit d(e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.m(true);
        eVar.j(true);
        return Unit.a;
    }

    @JvmStatic
    public static final /* synthetic */ void g(TchChatLogMeta self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = h;
        if (output.o(serialDesc, 0) || self.chatLogId != 0) {
            output.s(serialDesc, 0, self.chatLogId);
        }
        if (output.o(serialDesc, 1) || self.type != b.NONE) {
            output.B(serialDesc, 1, pVarArr[1], self.type);
        }
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.serviceId, "")) {
            output.n(serialDesc, 2, self.serviceId);
        }
        if (output.o(serialDesc, 3) || self.messageId != 0) {
            output.s(serialDesc, 3, self.messageId);
        }
        if (output.o(serialDesc, 4) || !self.needRefresh) {
            output.m(serialDesc, 4, self.needRefresh);
        }
        if (!output.o(serialDesc, 5) && Intrinsics.e(self.jsonString, "")) {
            return;
        }
        output.n(serialDesc, 5, self.jsonString);
    }

    public final TchChatLogMeta c() {
        try {
            Ry0.b bVarB = w.b((Ry0.b) null, new Function1() { // from class: ks.a
                public final Object invoke(Object obj) {
                    return TchChatLogMeta.d((e) obj);
                }
            }, 1, (Object) null);
            if (c.a[this.type.ordinal()] != 1) {
                throw new ClassNotFoundException();
            }
            Object objC = bVarB.c(TchQuizMeta.Companion.serializer(), this.jsonString);
            ((TchQuizMeta) objC).e(this);
            return (TchQuizMeta) objC;
        } catch (Exception unused) {
            return this;
        }
    }

    public final void e(TchChatLogMeta other) {
        Intrinsics.j(other, "other");
        this.chatLogId = other.chatLogId;
        this.type = other.type;
        this.serviceId = other.serviceId;
        this.messageId = other.messageId;
        this.needRefresh = other.needRefresh;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getNeedRefresh() {
        return this.needRefresh;
    }

    public TchChatLogMeta() {
        this.type = b.NONE;
        this.serviceId = "";
        this.needRefresh = true;
        this.jsonString = "";
    }

    public TchChatLogMeta(H h2) {
        Intrinsics.j(h2, "tchChatLogMetaEntity");
        this.type = b.NONE;
        this.serviceId = "";
        this.needRefresh = true;
        this.jsonString = "";
        this.chatLogId = h2.getChatLogId();
        this.type = b.INSTANCE.a(h2.getType());
        this.serviceId = h2.getServiceId();
        this.messageId = h2.getMessageId();
        this.needRefresh = h2.getNeedRefresh();
        this.jsonString = h2.getValue();
    }
}
