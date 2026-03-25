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
import com.kakao.talk.drawer.model.DrawerChatLogForForward;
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

/* JADX INFO: compiled from: DrawerForwardData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b$\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002\";B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eBO\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u001eR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010'\u0012\u0004\b)\u0010&\u001a\u0004\b(\u0010\u001cR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b.\u0010&\u001a\u0004\b,\u0010-R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u00100\u0012\u0004\b3\u0010&\u001a\u0004\b1\u00102R \u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u00100\u0012\u0004\b6\u0010&\u001a\u0004\b5\u00102R \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b:\u0010&\u001a\u0004\b\"\u00109¨\u0006<"}, d2 = {"Lcom/kakao/talk/drawer/model/DrawerForwardData;", "", "", "status", "", "authorNickname", "", "chatId", "", "noSeen", "notSuccessful", "Lcom/kakao/talk/drawer/model/DrawerChatLogForForward;", "chatLog", "<init>", "(ILjava/lang/String;JZZLcom/kakao/talk/drawer/model/DrawerChatLogForForward;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/lang/String;JZZLcom/kakao/talk/drawer/model/DrawerChatLogForForward;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "b", "(Lcom/kakao/talk/drawer/model/DrawerForwardData;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getStatus", "getStatus$annotations", "()V", "Ljava/lang/String;", "getAuthorNickname", "getAuthorNickname$annotations", "c", "J", "getChatId", "()J", "getChatId$annotations", "d", "Z", "getNoSeen", "()Z", "getNoSeen$annotations", "e", "getNotSuccessful", "getNotSuccessful$annotations", "f", "Lcom/kakao/talk/drawer/model/DrawerChatLogForForward;", "()Lcom/kakao/talk/drawer/model/DrawerChatLogForForward;", "getChatLog$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerForwardData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int status;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String authorNickname;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean noSeen;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean notSuccessful;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final DrawerChatLogForForward chatLog;

    /* JADX INFO: compiled from: DrawerForwardData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/DrawerForwardData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/DrawerForwardData;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<DrawerForwardData> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DrawerForwardData.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/model/DrawerForwardData.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/model/DrawerForwardData;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/model/DrawerForwardData;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/model/DrawerForwardData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<DrawerForwardData> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.model.DrawerForwardData", aVar, 6);
            j0.p("status", false);
            j0.p("authorNickname", true);
            j0.p("chatId", false);
            j0.p("noSeen", false);
            j0.p("notSuccessful", false);
            j0.p("chatLog", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DrawerForwardData deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            boolean z;
            boolean z2;
            int i;
            String str;
            DrawerChatLogForForward drawerChatLogForForward;
            long j;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                iE = cVarB.e(serialDescriptor, 0);
                String str2 = (String) cVarB.y(serialDescriptor, 1, Y0.a, (Object) null);
                long jD = cVarB.d(serialDescriptor, 2);
                boolean zC = cVarB.C(serialDescriptor, 3);
                boolean zC2 = cVarB.C(serialDescriptor, 4);
                drawerChatLogForForward = (DrawerChatLogForForward) cVarB.s(serialDescriptor, 5, DrawerChatLogForForward.a.a, (Object) null);
                z = zC;
                z2 = zC2;
                i = 63;
                str = str2;
                j = jD;
            } else {
                boolean z3 = true;
                iE = 0;
                String str3 = null;
                DrawerChatLogForForward drawerChatLogForForward2 = null;
                long jD2 = 0;
                boolean zC3 = false;
                boolean zC4 = false;
                int i2 = 0;
                while (z3) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z3 = false;
                            continue;
                        case 0:
                            iE = cVarB.e(serialDescriptor, 0);
                            i2 |= 1;
                            continue;
                        case 1:
                            str3 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str3);
                            i2 |= 2;
                            break;
                        case 2:
                            jD2 = cVarB.d(serialDescriptor, 2);
                            i2 |= 4;
                            break;
                        case 3:
                            zC3 = cVarB.C(serialDescriptor, 3);
                            i2 |= 8;
                            break;
                        case 4:
                            zC4 = cVarB.C(serialDescriptor, 4);
                            i2 |= 16;
                            break;
                        case 5:
                            drawerChatLogForForward2 = (DrawerChatLogForForward) cVarB.s(serialDescriptor, 5, DrawerChatLogForForward.a.a, drawerChatLogForForward2);
                            i2 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                z = zC3;
                z2 = zC4;
                i = i2;
                str = str3;
                drawerChatLogForForward = drawerChatLogForForward2;
                j = jD2;
            }
            int i3 = iE;
            cVarB.c(serialDescriptor);
            return new DrawerForwardData(i, i3, str, j, z, z2, drawerChatLogForForward, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, DrawerForwardData value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            DrawerForwardData.b(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializerU = Ny0.a.u(Y0.a);
            i iVar = i.a;
            return new KSerializer[]{X.a, kSerializerU, i0.a, iVar, iVar, DrawerChatLogForForward.a.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ DrawerForwardData(int i, int i2, String str, long j, boolean z, boolean z2, DrawerChatLogForForward drawerChatLogForForward, T0 t0) {
        if (61 != (i & 61)) {
            E0.b(i, 61, a.a.getDescriptor());
        }
        this.status = i2;
        if ((i & 2) == 0) {
            this.authorNickname = null;
        } else {
            this.authorNickname = str;
        }
        this.chatId = j;
        this.noSeen = z;
        this.notSuccessful = z2;
        this.chatLog = drawerChatLogForForward;
    }

    @JvmStatic
    public static final /* synthetic */ void b(DrawerForwardData self, d output, SerialDescriptor serialDesc) {
        output.l(serialDesc, 0, self.status);
        if (output.o(serialDesc, 1) || self.authorNickname != null) {
            output.z(serialDesc, 1, Y0.a, self.authorNickname);
        }
        output.s(serialDesc, 2, self.chatId);
        output.m(serialDesc, 3, self.noSeen);
        output.m(serialDesc, 4, self.notSuccessful);
        output.B(serialDesc, 5, DrawerChatLogForForward.a.a, self.chatLog);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DrawerChatLogForForward getChatLog() {
        return this.chatLog;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerForwardData)) {
            return false;
        }
        DrawerForwardData drawerForwardData = (DrawerForwardData) other;
        return this.status == drawerForwardData.status && Intrinsics.e(this.authorNickname, drawerForwardData.authorNickname) && this.chatId == drawerForwardData.chatId && this.noSeen == drawerForwardData.noSeen && this.notSuccessful == drawerForwardData.notSuccessful && Intrinsics.e(this.chatLog, drawerForwardData.chatLog);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        String str = this.authorNickname;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.chatId)) * 31) + Boolean.hashCode(this.noSeen)) * 31) + Boolean.hashCode(this.notSuccessful)) * 31) + this.chatLog.hashCode();
    }

    public String toString() {
        return "DrawerForwardData(status=" + this.status + ", authorNickname=" + this.authorNickname + ", chatId=" + this.chatId + ", noSeen=" + this.noSeen + ", notSuccessful=" + this.notSuccessful + ", chatLog=" + this.chatLog + ")";
    }

    public DrawerForwardData(int i, String str, long j, boolean z, boolean z2, DrawerChatLogForForward drawerChatLogForForward) {
        Intrinsics.j(drawerChatLogForForward, "chatLog");
        this.status = i;
        this.authorNickname = str;
        this.chatId = j;
        this.noSeen = z;
        this.notSuccessful = z2;
        this.chatLog = drawerChatLogForForward;
    }
}
