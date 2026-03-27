package com.kakao.talk.drawer.warehouse.repository.api.data;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
import Qy0.i0;
import Xv.e;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.drawer.warehouse.model.WarehouseKey;
import iq.EnumC2825b;
import java.util.List;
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
import kw.b;
import kw.k;

/* JADX INFO: compiled from: Link.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b5\b\u0087\b\u0018\u0000 f2\u00020\u0001:\u0002gfB\u008d\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b-\u0010.J\u001a\u00101\u001a\u00020\u00102\b\u00100\u001a\u0004\u0018\u00010/H\u0096\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00102\u0006\u00100\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0002H\u0016¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b8\u0010&R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u0010:\u0012\u0004\b<\u0010=\u001a\u0004\b;\u0010&R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bA\u0010=\u001a\u0004\b@\u0010$R \u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010?\u0012\u0004\bD\u0010=\u001a\u0004\bC\u0010$R \u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bE\u0010?\u0012\u0004\bG\u0010=\u001a\u0004\bF\u0010$R \u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bH\u0010?\u0012\u0004\bJ\u0010=\u001a\u0004\bI\u0010$R \u0010\u000b\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bK\u0010:\u0012\u0004\bM\u0010=\u001a\u0004\bL\u0010&R \u0010\f\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bN\u0010:\u0012\u0004\bP\u0010=\u001a\u0004\bO\u0010&R \u0010\r\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b?\u0010:\u0012\u0004\bR\u0010=\u001a\u0004\bQ\u0010&R \u0010\u000e\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\bS\u0010:\u0012\u0004\bU\u0010=\u001a\u0004\bT\u0010&R \u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bV\u0010N\u0012\u0004\bX\u0010=\u001a\u0004\bW\u00107R(\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bY\u0010%\u0012\u0004\b]\u0010=\u001a\u0004\bZ\u0010+\"\u0004\b[\u0010\\R \u0010\u0012\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b^\u0010?\u0012\u0004\b`\u0010=\u001a\u0004\b_\u0010$R \u0010\u0013\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\ba\u0010?\u0012\u0004\bc\u0010=\u001a\u0004\bb\u0010$R\u0014\u0010e\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010+¨\u0006h"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/Link;", "LXv/e;", "", "seen0", "", "id", "", "chatId", "logId", "authorId", "warehouseId", "url", "title", "imageUrl", "description", "suspected", "", "bookmarked", "createdAt", "updatedAt", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;JJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZJJLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/Link;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "j0", "()Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "m", "()J", "Z", "()Ljava/lang/String;", "Lkw/b;", "b0", "()Lkw/b;", "l0", "()Z", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "A", "()Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "", "other", "equals", "(Ljava/lang/Object;)Z", "LXv/d;", "o0", "(LXv/d;)Z", "hashCode", "()I", "toString", "C", "Ljava/lang/String;", "getId", "getId$annotations", "()V", "D", "J", "getChatId", "getChatId$annotations", "E", "getLogId", "getLogId$annotations", "F", "getAuthorId", "getAuthorId$annotations", "G", "getWarehouseId", "getWarehouseId$annotations", "H", "getUrl", "getUrl$annotations", "I", "e", "getTitle$annotations", "d", "getImageUrl$annotations", "K", "c", "getDescription$annotations", "L", "getSuspected", "getSuspected$annotations", "M", "getBookmarked", "setBookmarked", "(Z)V", "getBookmarked$annotations", "N", "getCreatedAt", "getCreatedAt$annotations", "O", "getUpdatedAt", "getUpdatedAt$annotations", "f", "isSuspected", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Link implements e {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int P = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final long logId;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final long authorId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final long warehouseId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final String url;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final String title;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final String imageUrl;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public final String description;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    public final int suspected;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    public boolean bookmarked;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final long createdAt;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    public final long updatedAt;

    /* JADX INFO: compiled from: Link.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/Link$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/Link;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<Link> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Link.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/warehouse/repository/api/data/Link.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/Link;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/warehouse/repository/api/data/Link;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/Link;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<Link> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.warehouse.repository.api.data.Link", aVar, 13);
            j0.p("id", false);
            j0.p("chatId", false);
            j0.p("logId", false);
            j0.p("authorId", false);
            j0.p("warehouseId", false);
            j0.p("url", true);
            j0.p("title", true);
            j0.p("imageUrl", true);
            j0.p("description", true);
            j0.p("suspected", true);
            j0.p("bookmarked", true);
            j0.p("createdAt", false);
            j0.p("updatedAt", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Link deserialize(Decoder decoder) throws UnknownFieldException {
            String strH;
            int i;
            long jD;
            boolean z;
            int i2;
            String str;
            String str2;
            String str3;
            String str4;
            long j;
            long j2;
            long j3;
            long j4;
            long j5;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i3 = 0;
            if (cVarB.i()) {
                strH = cVarB.h(serialDescriptor, 0);
                long jD2 = cVarB.d(serialDescriptor, 1);
                long jD3 = cVarB.d(serialDescriptor, 2);
                long jD4 = cVarB.d(serialDescriptor, 3);
                long jD5 = cVarB.d(serialDescriptor, 4);
                String strH2 = cVarB.h(serialDescriptor, 5);
                String strH3 = cVarB.h(serialDescriptor, 6);
                String strH4 = cVarB.h(serialDescriptor, 7);
                String strH5 = cVarB.h(serialDescriptor, 8);
                int iE = cVarB.e(serialDescriptor, 9);
                boolean zC = cVarB.C(serialDescriptor, 10);
                long jD6 = cVarB.d(serialDescriptor, 11);
                jD = cVarB.d(serialDescriptor, 12);
                z = zC;
                i2 = iE;
                str = strH4;
                str2 = strH3;
                str3 = strH2;
                str4 = strH5;
                i = 8191;
                j = jD5;
                j2 = jD2;
                j3 = jD3;
                j4 = jD4;
                j5 = jD6;
            } else {
                strH = null;
                long jD7 = 0;
                String strH6 = null;
                String strH7 = null;
                String strH8 = null;
                String strH9 = null;
                boolean z2 = true;
                boolean zC2 = false;
                int iE2 = 0;
                long jD8 = 0;
                long jD9 = 0;
                long jD10 = 0;
                long jD11 = 0;
                long jD12 = 0;
                while (z2) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z2 = false;
                            break;
                        case 0:
                            i3 |= 1;
                            strH = cVarB.h(serialDescriptor, 0);
                            continue;
                        case 1:
                            jD9 = cVarB.d(serialDescriptor, 1);
                            i3 |= 2;
                            continue;
                        case 2:
                            jD10 = cVarB.d(serialDescriptor, 2);
                            i3 |= 4;
                            break;
                        case 3:
                            jD11 = cVarB.d(serialDescriptor, 3);
                            i3 |= 8;
                            break;
                        case 4:
                            jD8 = cVarB.d(serialDescriptor, 4);
                            i3 |= 16;
                            break;
                        case 5:
                            strH8 = cVarB.h(serialDescriptor, 5);
                            i3 |= 32;
                            break;
                        case 6:
                            strH7 = cVarB.h(serialDescriptor, 6);
                            i3 |= 64;
                            break;
                        case 7:
                            strH6 = cVarB.h(serialDescriptor, 7);
                            i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        case 8:
                            strH9 = cVarB.h(serialDescriptor, 8);
                            i3 |= 256;
                            break;
                        case 9:
                            iE2 = cVarB.e(serialDescriptor, 9);
                            i3 |= 512;
                            break;
                        case 10:
                            zC2 = cVarB.C(serialDescriptor, 10);
                            i3 |= 1024;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            jD12 = cVarB.d(serialDescriptor, 11);
                            i3 |= 2048;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            jD7 = cVarB.d(serialDescriptor, 12);
                            i3 |= 4096;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i3;
                jD = jD7;
                z = zC2;
                i2 = iE2;
                str = strH6;
                str2 = strH7;
                str3 = strH8;
                str4 = strH9;
                j = jD8;
                j2 = jD9;
                j3 = jD10;
                j4 = jD11;
                j5 = jD12;
            }
            String str5 = strH;
            cVarB.c(serialDescriptor);
            return new Link(i, str5, j2, j3, j4, j, str3, str2, str, str4, i2, z, j5, jD, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, Link value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            Link.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            i0 i0Var = i0.a;
            return new KSerializer[]{y0, i0Var, i0Var, i0Var, i0Var, y0, y0, y0, y0, X.a, i.a, i0Var, i0Var};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ Link(int i, String str, long j, long j2, long j3, long j4, String str2, String str3, String str4, String str5, int i2, boolean z, long j5, long j6, T0 t0) {
        if (6175 != (i & 6175)) {
            E0.b(i, 6175, a.a.getDescriptor());
        }
        this.id = str;
        this.chatId = j;
        this.logId = j2;
        this.authorId = j3;
        this.warehouseId = j4;
        if ((i & 32) == 0) {
            this.url = "";
        } else {
            this.url = str2;
        }
        if ((i & 64) == 0) {
            this.title = "";
        } else {
            this.title = str3;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.imageUrl = "";
        } else {
            this.imageUrl = str4;
        }
        if ((i & 256) == 0) {
            this.description = "";
        } else {
            this.description = str5;
        }
        if ((i & 512) == 0) {
            this.suspected = 0;
        } else {
            this.suspected = i2;
        }
        if ((i & 1024) == 0) {
            this.bookmarked = false;
        } else {
            this.bookmarked = z;
        }
        this.createdAt = j5;
        this.updatedAt = j6;
    }

    @JvmStatic
    public static final /* synthetic */ void g(Link self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.id);
        output.s(serialDesc, 1, self.chatId);
        output.s(serialDesc, 2, self.logId);
        output.s(serialDesc, 3, self.authorId);
        output.s(serialDesc, 4, self.warehouseId);
        if (output.o(serialDesc, 5) || !Intrinsics.e(self.getUrl(), "")) {
            output.n(serialDesc, 5, self.getUrl());
        }
        if (output.o(serialDesc, 6) || !Intrinsics.e(self.getTitle(), "")) {
            output.n(serialDesc, 6, self.getTitle());
        }
        if (output.o(serialDesc, 7) || !Intrinsics.e(self.getImageUrl(), "")) {
            output.n(serialDesc, 7, self.getImageUrl());
        }
        if (output.o(serialDesc, 8) || !Intrinsics.e(self.getDescription(), "")) {
            output.n(serialDesc, 8, self.getDescription());
        }
        if (output.o(serialDesc, 9) || self.suspected != 0) {
            output.l(serialDesc, 9, self.suspected);
        }
        if (output.o(serialDesc, 10) || self.bookmarked) {
            output.m(serialDesc, 10, self.bookmarked);
        }
        output.s(serialDesc, 11, self.createdAt);
        output.s(serialDesc, 12, self.updatedAt);
    }

    @Override // Xv.d
    public ContentIdentifier A() {
        return new ContentIdentifier(this.logId, (String) null, (String) null, k.LINK, false, (List) null, 54, (DefaultConstructorMarker) null);
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: Z, reason: from getter */
    public String getId() {
        return this.id;
    }

    @Override // Xv.d
    public b b0() {
        return b.LINK;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        return (other instanceof Link) && Intrinsics.e(((Link) other).j0(), j0());
    }

    public boolean f() {
        return this.suspected != 0;
    }

    @Override // Xv.e
    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return j0().hashCode();
    }

    @Override // Xv.d
    public WarehouseKey j0() {
        return new WarehouseKey(this.id, this.warehouseId);
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: l0, reason: from getter */
    public boolean getBookmarked() {
        return this.bookmarked;
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: m, reason: from getter */
    public long getCreatedAt() {
        return this.createdAt;
    }

    @Override // Xv.d
    public boolean o0(Xv.d other) {
        Intrinsics.j(other, "other");
        if (!(other instanceof Link)) {
            return false;
        }
        Link link = (Link) other;
        return Intrinsics.e(link.j0(), j0()) && Intrinsics.e(link.getTitle(), getTitle()) && Intrinsics.e(link.getImageUrl(), getImageUrl()) && Intrinsics.e(link.getDescription(), getDescription()) && link.suspected == this.suspected && link.bookmarked == this.bookmarked && link.updatedAt == this.updatedAt;
    }

    public String toString() {
        return "Link(id=" + this.id + ", chatId=" + this.chatId + ", logId=" + this.logId + ", authorId=" + this.authorId + ", warehouseId=" + this.warehouseId + ", url=" + this.url + ", title=" + this.title + ", imageUrl=" + this.imageUrl + ", description=" + this.description + ", suspected=" + this.suspected + ", bookmarked=" + this.bookmarked + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }
}
