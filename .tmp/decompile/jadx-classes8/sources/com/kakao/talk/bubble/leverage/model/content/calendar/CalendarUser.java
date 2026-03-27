package com.kakao.talk.bubble.leverage.model.content.calendar;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: CalendarUser.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002 /B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010!\u0012\u0004\b%\u0010&\u001a\u0004\b\"\u0010\u001a\"\u0004\b#\u0010$R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010(\u0012\u0004\b,\u0010&\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010!\u0012\u0004\b.\u0010&\u001a\u0004\b \u0010\u001a\"\u0004\b-\u0010$¨\u00060"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;", "", "", "accountId", "", "talkUserId", "nickName", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;JLjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "c", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAccountId", "setAccountId", "(Ljava/lang/String;)V", "getAccountId$annotations", "()V", "b", "J", "()J", "setTalkUserId", "(J)V", "getTalkUserId$annotations", "setNickName", "getNickName$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CalendarUser {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String accountId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public long talkUserId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String nickName;

    /* JADX INFO: compiled from: CalendarUser.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CalendarUser> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CalendarUser.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<CalendarUser> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.content.calendar.CalendarUser", aVar, 3);
            j0.p("accountId", true);
            j0.p("talkUserId", true);
            j0.p("nickname", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CalendarUser deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            long j;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            String str3 = null;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str4 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                long jD = cVarB.d(serialDescriptor, 1);
                str2 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                i = 7;
                str = str4;
                j = jD;
            } else {
                boolean z = true;
                int i2 = 0;
                long jD2 = 0;
                String str5 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                        i2 |= 1;
                    } else if (iU == 1) {
                        jD2 = cVarB.d(serialDescriptor, 1);
                        i2 |= 2;
                    } else {
                        if (iU != 2) {
                            throw new UnknownFieldException(iU);
                        }
                        str5 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str5);
                        i2 |= 4;
                    }
                }
                i = i2;
                str = str3;
                str2 = str5;
                j = jD2;
            }
            cVarB.c(serialDescriptor);
            return new CalendarUser(i, str, j, str2, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, CalendarUser value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            CalendarUser.d(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{Ny0.a.u(y0), i0.a, Ny0.a.u(y0)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public CalendarUser() {
        this((String) null, 0L, (String) null, 7, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void d(CalendarUser self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.accountId != null) {
            output.z(serialDesc, 0, Y0.a, self.accountId);
        }
        if (output.o(serialDesc, 1) || self.talkUserId != -1) {
            output.s(serialDesc, 1, self.talkUserId);
        }
        if (!output.o(serialDesc, 2) && self.nickName == null) {
            return;
        }
        output.z(serialDesc, 2, Y0.a, self.nickName);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getTalkUserId() {
        return this.talkUserId;
    }

    public final boolean c() {
        return (this.accountId == null || this.talkUserId == -1) ? false : true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarUser)) {
            return false;
        }
        CalendarUser calendarUser = (CalendarUser) other;
        return Intrinsics.e(this.accountId, calendarUser.accountId) && this.talkUserId == calendarUser.talkUserId && Intrinsics.e(this.nickName, calendarUser.nickName);
    }

    public int hashCode() {
        String str = this.accountId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.talkUserId)) * 31;
        String str2 = this.nickName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CalendarUser(accountId=" + this.accountId + ", talkUserId=" + this.talkUserId + ", nickName=" + this.nickName + ")";
    }

    public /* synthetic */ CalendarUser(int i, String str, long j, String str2, T0 t0) {
        if ((i & 1) == 0) {
            this.accountId = null;
        } else {
            this.accountId = str;
        }
        if ((i & 2) == 0) {
            this.talkUserId = -1L;
        } else {
            this.talkUserId = j;
        }
        if ((i & 4) == 0) {
            this.nickName = null;
        } else {
            this.nickName = str2;
        }
    }

    public CalendarUser(String str, long j, String str2) {
        this.accountId = str;
        this.talkUserId = j;
        this.nickName = str2;
    }

    public /* synthetic */ CalendarUser(String str, long j, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? -1L : j, (i & 4) != 0 ? null : str2);
    }
}
