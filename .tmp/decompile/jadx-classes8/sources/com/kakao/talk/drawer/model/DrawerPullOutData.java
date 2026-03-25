package com.kakao.talk.drawer.model;

import My0.o;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
import Qy0.i0;
import com.kakao.talk.drawer.model.DrawerChatLogForPullOut;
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

/* JADX INFO: compiled from: DrawerPullOutData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\"\b\u0087\b\u0018\u0000 92\u00020\u0001:\u0002\"9BW\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010\u001cR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b)\u0010%\u001a\u0004\b&\u0010(R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b-\u0010%\u001a\u0004\b*\u0010,R \u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010'\u0012\u0004\b0\u0010%\u001a\u0004\b/\u0010(R \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b4\u0010%\u001a\u0004\b.\u00103R \u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u00102\u0012\u0004\b6\u0010%\u001a\u0004\b1\u00103R \u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u00107\u0012\u0004\b8\u0010%\u001a\u0004\b5\u0010\u001e¨\u0006:"}, d2 = {"Lcom/kakao/talk/drawer/model/DrawerPullOutData;", "", "", "seen0", "", "authorNickname", "", "chatId", "Lcom/kakao/talk/drawer/model/DrawerChatLogForPullOut;", "chatLog", "logId", "", "noSeen", "notSuccessful", "status", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;JLcom/kakao/talk/drawer/model/DrawerChatLogForPullOut;JZZILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/drawer/model/DrawerPullOutData;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAuthorNickname$annotations", "()V", "b", "J", "()J", "getChatId$annotations", "c", "Lcom/kakao/talk/drawer/model/DrawerChatLogForPullOut;", "()Lcom/kakao/talk/drawer/model/DrawerChatLogForPullOut;", "getChatLog$annotations", "d", "getLogId", "getLogId$annotations", "e", "Z", "()Z", "getNoSeen$annotations", "f", "getNotSuccessful$annotations", "I", "getStatus$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerPullOutData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String authorNickname;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final DrawerChatLogForPullOut chatLog;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long logId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean noSeen;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean notSuccessful;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final int status;

    /* JADX INFO: compiled from: DrawerPullOutData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/DrawerPullOutData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/DrawerPullOutData;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<DrawerPullOutData> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DrawerPullOutData.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/model/DrawerPullOutData.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/model/DrawerPullOutData;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/model/DrawerPullOutData;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/model/DrawerPullOutData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<DrawerPullOutData> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.model.DrawerPullOutData", aVar, 7);
            j0.p("authorNickname", true);
            j0.p("chatId", false);
            j0.p("chatLog", false);
            j0.p("logId", false);
            j0.p("noSeen", false);
            j0.p("notSuccessful", false);
            j0.p("status", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DrawerPullOutData deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            DrawerChatLogForPullOut drawerChatLogForPullOut;
            boolean z;
            boolean z2;
            int i;
            long j;
            String str;
            long j2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.c cVarB = decoder.b(serialDescriptor);
            int i2 = 6;
            int i3 = 5;
            if (cVarB.i()) {
                String str2 = (String) cVarB.y(serialDescriptor, 0, Y0.a, (Object) null);
                long jD = cVarB.d(serialDescriptor, 1);
                DrawerChatLogForPullOut drawerChatLogForPullOut2 = (DrawerChatLogForPullOut) cVarB.s(serialDescriptor, 2, DrawerChatLogForPullOut.a.a, (Object) null);
                long jD2 = cVarB.d(serialDescriptor, 3);
                boolean zC = cVarB.C(serialDescriptor, 4);
                boolean zC2 = cVarB.C(serialDescriptor, 5);
                str = str2;
                iE = cVarB.e(serialDescriptor, 6);
                z = zC2;
                z2 = zC;
                i = 127;
                drawerChatLogForPullOut = drawerChatLogForPullOut2;
                j = jD;
                j2 = jD2;
            } else {
                boolean z3 = true;
                int iE2 = 0;
                String str3 = null;
                long jD3 = 0;
                long jD4 = 0;
                boolean zC3 = false;
                boolean zC4 = false;
                int i4 = 0;
                DrawerChatLogForPullOut drawerChatLogForPullOut3 = null;
                while (z3) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z3 = false;
                            i3 = 5;
                            break;
                        case 0:
                            str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                            i4 |= 1;
                            i2 = 6;
                            i3 = 5;
                            break;
                        case 1:
                            jD3 = cVarB.d(serialDescriptor, 1);
                            i4 |= 2;
                            break;
                        case 2:
                            drawerChatLogForPullOut3 = (DrawerChatLogForPullOut) cVarB.s(serialDescriptor, 2, DrawerChatLogForPullOut.a.a, drawerChatLogForPullOut3);
                            i4 |= 4;
                            break;
                        case 3:
                            jD4 = cVarB.d(serialDescriptor, 3);
                            i4 |= 8;
                            break;
                        case 4:
                            zC4 = cVarB.C(serialDescriptor, 4);
                            i4 |= 16;
                            break;
                        case 5:
                            zC3 = cVarB.C(serialDescriptor, i3);
                            i4 |= 32;
                            break;
                        case 6:
                            iE2 = cVarB.e(serialDescriptor, i2);
                            i4 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                iE = iE2;
                drawerChatLogForPullOut = drawerChatLogForPullOut3;
                z = zC3;
                z2 = zC4;
                i = i4;
                j = jD3;
                str = str3;
                j2 = jD4;
            }
            cVarB.c(serialDescriptor);
            return new DrawerPullOutData(i, str, j, drawerChatLogForPullOut, j2, z2, z, iE, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, DrawerPullOutData value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            DrawerPullOutData.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            i0 i0Var = i0.a;
            i iVar = i.a;
            return new KSerializer[]{Ny0.a.u(Y0.a), i0Var, DrawerChatLogForPullOut.a.a, i0Var, iVar, iVar, X.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ DrawerPullOutData(int i, String str, long j, DrawerChatLogForPullOut drawerChatLogForPullOut, long j2, boolean z, boolean z2, int i2, T0 t0) {
        if (126 != (i & 126)) {
            E0.b(i, 126, a.a.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.authorNickname = null;
        } else {
            this.authorNickname = str;
        }
        this.chatId = j;
        this.chatLog = drawerChatLogForPullOut;
        this.logId = j2;
        this.noSeen = z;
        this.notSuccessful = z2;
        this.status = i2;
    }

    @JvmStatic
    public static final /* synthetic */ void g(DrawerPullOutData self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.authorNickname != null) {
            output.z(serialDesc, 0, Y0.a, self.authorNickname);
        }
        output.s(serialDesc, 1, self.chatId);
        output.B(serialDesc, 2, DrawerChatLogForPullOut.a.a, self.chatLog);
        output.s(serialDesc, 3, self.logId);
        output.m(serialDesc, 4, self.noSeen);
        output.m(serialDesc, 5, self.notSuccessful);
        output.l(serialDesc, 6, self.status);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAuthorNickname() {
        return this.authorNickname;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DrawerChatLogForPullOut getChatLog() {
        return this.chatLog;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getNoSeen() {
        return this.noSeen;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getNotSuccessful() {
        return this.notSuccessful;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerPullOutData)) {
            return false;
        }
        DrawerPullOutData drawerPullOutData = (DrawerPullOutData) other;
        return Intrinsics.e(this.authorNickname, drawerPullOutData.authorNickname) && this.chatId == drawerPullOutData.chatId && Intrinsics.e(this.chatLog, drawerPullOutData.chatLog) && this.logId == drawerPullOutData.logId && this.noSeen == drawerPullOutData.noSeen && this.notSuccessful == drawerPullOutData.notSuccessful && this.status == drawerPullOutData.status;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.authorNickname;
        return ((((((((((((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.chatId)) * 31) + this.chatLog.hashCode()) * 31) + Long.hashCode(this.logId)) * 31) + Boolean.hashCode(this.noSeen)) * 31) + Boolean.hashCode(this.notSuccessful)) * 31) + Integer.hashCode(this.status);
    }

    public String toString() {
        return "DrawerPullOutData(authorNickname=" + this.authorNickname + ", chatId=" + this.chatId + ", chatLog=" + this.chatLog + ", logId=" + this.logId + ", noSeen=" + this.noSeen + ", notSuccessful=" + this.notSuccessful + ", status=" + this.status + ")";
    }
}
