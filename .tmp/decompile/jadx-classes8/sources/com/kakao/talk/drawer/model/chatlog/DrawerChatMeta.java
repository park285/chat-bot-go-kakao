package com.kakao.talk.drawer.model.chatlog;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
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

/* JADX INFO: compiled from: DrawerChatInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b \b\u0087\b\u0018\u0000 72\u00020\u0001:\u0002\"7BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eBU\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010&\u001a\u0004\b)\u0010*R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010(\u0012\u0004\b-\u0010&\u001a\u0004\b\"\u0010*R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010.\u0012\u0004\b/\u0010&\u001a\u0004\b'\u0010\u001cR \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010#\u0012\u0004\b1\u0010&\u001a\u0004\b0\u0010\u001eR \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00102\u0012\u0004\b4\u0010&\u001a\u0004\b,\u00103R \u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u00102\u0012\u0004\b6\u0010&\u001a\u0004\b5\u00103¨\u00068"}, d2 = {"Lcom/kakao/talk/drawer/model/chatlog/DrawerChatMeta;", "", "", "type", "", "revision", "authorId", "", "content", "updatedAt", "", "neverShowAgain", "isIconMode", "<init>", "(IJJLjava/lang/String;IZZ)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IIJJLjava/lang/String;IZZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/drawer/model/chatlog/DrawerChatMeta;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "getType$annotations", "()V", "b", "J", "d", "()J", "getRevision$annotations", "c", "getAuthorId$annotations", "Ljava/lang/String;", "getContent$annotations", "f", "getUpdatedAt$annotations", "Z", "()Z", "getNeverShowAgain$annotations", "g", "isIconMode$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerChatMeta {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long revision;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long authorId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String content;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int updatedAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean neverShowAgain;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isIconMode;

    /* JADX INFO: compiled from: DrawerChatInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/chatlog/DrawerChatMeta$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/chatlog/DrawerChatMeta;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<DrawerChatMeta> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DrawerChatInfo.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/model/chatlog/DrawerChatMeta.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/model/chatlog/DrawerChatMeta;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/model/chatlog/DrawerChatMeta;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/model/chatlog/DrawerChatMeta;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<DrawerChatMeta> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.model.chatlog.DrawerChatMeta", aVar, 7);
            j0.p("type", true);
            j0.p("revision", true);
            j0.p("authorId", true);
            j0.p("content", true);
            j0.p("updatedAt", true);
            j0.p("neverShowAgain", true);
            j0.p("isIconMode", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DrawerChatMeta deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            boolean zC;
            boolean z;
            String str;
            int i;
            int i2;
            long j;
            long j2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                iE = cVarB.e(serialDescriptor, 0);
                long jD = cVarB.d(serialDescriptor, 1);
                long jD2 = cVarB.d(serialDescriptor, 2);
                String strH = cVarB.h(serialDescriptor, 3);
                int iE2 = cVarB.e(serialDescriptor, 4);
                boolean zC2 = cVarB.C(serialDescriptor, 5);
                zC = cVarB.C(serialDescriptor, 6);
                z = zC2;
                str = strH;
                i = iE2;
                i2 = 127;
                j = jD;
                j2 = jD2;
            } else {
                String strH2 = null;
                boolean z2 = true;
                iE = 0;
                int iE3 = 0;
                int i3 = 0;
                long jD3 = 0;
                long jD4 = 0;
                boolean zC3 = false;
                boolean zC4 = false;
                while (z2) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z2 = false;
                            continue;
                        case 0:
                            iE = cVarB.e(serialDescriptor, 0);
                            i3 |= 1;
                            continue;
                        case 1:
                            jD3 = cVarB.d(serialDescriptor, 1);
                            i3 |= 2;
                            break;
                        case 2:
                            jD4 = cVarB.d(serialDescriptor, 2);
                            i3 |= 4;
                            break;
                        case 3:
                            strH2 = cVarB.h(serialDescriptor, 3);
                            i3 |= 8;
                            break;
                        case 4:
                            iE3 = cVarB.e(serialDescriptor, 4);
                            i3 |= 16;
                            break;
                        case 5:
                            zC4 = cVarB.C(serialDescriptor, 5);
                            i3 |= 32;
                            break;
                        case 6:
                            zC3 = cVarB.C(serialDescriptor, 6);
                            i3 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                zC = zC3;
                z = zC4;
                str = strH2;
                i = iE3;
                i2 = i3;
                j = jD3;
                j2 = jD4;
            }
            int i4 = iE;
            cVarB.c(serialDescriptor);
            return new DrawerChatMeta(i2, i4, j, j2, str, i, z, zC, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, DrawerChatMeta value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            DrawerChatMeta.h(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            X x = X.a;
            i0 i0Var = i0.a;
            i iVar = i.a;
            return new KSerializer[]{x, i0Var, i0Var, Y0.a, x, iVar, iVar};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public DrawerChatMeta() {
        this(0, 0L, 0L, (String) null, 0, false, false, 127, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void h(DrawerChatMeta self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.type != 0) {
            output.l(serialDesc, 0, self.type);
        }
        if (output.o(serialDesc, 1) || self.revision != 0) {
            output.s(serialDesc, 1, self.revision);
        }
        if (output.o(serialDesc, 2) || self.authorId != 0) {
            output.s(serialDesc, 2, self.authorId);
        }
        if (output.o(serialDesc, 3) || !Intrinsics.e(self.content, "")) {
            output.n(serialDesc, 3, self.content);
        }
        if (output.o(serialDesc, 4) || self.updatedAt != 0) {
            output.l(serialDesc, 4, self.updatedAt);
        }
        if (output.o(serialDesc, 5) || self.neverShowAgain) {
            output.m(serialDesc, 5, self.neverShowAgain);
        }
        if (output.o(serialDesc, 6) || self.isIconMode) {
            output.m(serialDesc, 6, self.isIconMode);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAuthorId() {
        return this.authorId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getNeverShowAgain() {
        return this.neverShowAgain;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerChatMeta)) {
            return false;
        }
        DrawerChatMeta drawerChatMeta = (DrawerChatMeta) other;
        return this.type == drawerChatMeta.type && this.revision == drawerChatMeta.revision && this.authorId == drawerChatMeta.authorId && Intrinsics.e(this.content, drawerChatMeta.content) && this.updatedAt == drawerChatMeta.updatedAt && this.neverShowAgain == drawerChatMeta.neverShowAgain && this.isIconMode == drawerChatMeta.isIconMode;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsIconMode() {
        return this.isIconMode;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.type) * 31) + Long.hashCode(this.revision)) * 31) + Long.hashCode(this.authorId)) * 31) + this.content.hashCode()) * 31) + Integer.hashCode(this.updatedAt)) * 31) + Boolean.hashCode(this.neverShowAgain)) * 31) + Boolean.hashCode(this.isIconMode);
    }

    public String toString() {
        return "DrawerChatMeta(type=" + this.type + ", revision=" + this.revision + ", authorId=" + this.authorId + ", content=" + this.content + ", updatedAt=" + this.updatedAt + ", neverShowAgain=" + this.neverShowAgain + ", isIconMode=" + this.isIconMode + ")";
    }

    public /* synthetic */ DrawerChatMeta(int i, int i2, long j, long j2, String str, int i3, boolean z, boolean z2, T0 t0) {
        if ((i & 1) == 0) {
            this.type = 0;
        } else {
            this.type = i2;
        }
        if ((i & 2) == 0) {
            this.revision = 0L;
        } else {
            this.revision = j;
        }
        if ((i & 4) == 0) {
            this.authorId = 0L;
        } else {
            this.authorId = j2;
        }
        if ((i & 8) == 0) {
            this.content = "";
        } else {
            this.content = str;
        }
        if ((i & 16) == 0) {
            this.updatedAt = 0;
        } else {
            this.updatedAt = i3;
        }
        if ((i & 32) == 0) {
            this.neverShowAgain = false;
        } else {
            this.neverShowAgain = z;
        }
        if ((i & 64) == 0) {
            this.isIconMode = false;
        } else {
            this.isIconMode = z2;
        }
    }

    public DrawerChatMeta(int i, long j, long j2, String str, int i2, boolean z, boolean z2) {
        Intrinsics.j(str, "content");
        this.type = i;
        this.revision = j;
        this.authorId = j2;
        this.content = str;
        this.updatedAt = i2;
        this.neverShowAgain = z;
        this.isIconMode = z2;
    }

    public /* synthetic */ DrawerChatMeta(int i, long j, long j2, String str, int i2, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0L : j, (i3 & 4) != 0 ? 0L : j2, (i3 & 8) != 0 ? "" : str, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? false : z2);
    }
}
