package com.kakao.talk.drawer.warehouse.repository.api.response;

import My0.o;
import Py0.c;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
import Qy0.i0;
import Xv.d;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.drawer.warehouse.model.WarehouseKey;
import com.kakao.talk.drawer.warehouse.repository.api.data.ContentIdentifier;
import iq.EnumC2825b;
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
import ry0.C2603J0;
import ry0.C2730t;

/* JADX INFO: compiled from: ChatItemV1.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0087\b\u0018\u0000 {2\u00020\u00012\u00020\u0002:\u0002r{B\u007f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016B\u009f\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u000e\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u000e\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0015\u0010\u001bJ'\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\tH\u0016¢\u0006\u0004\b1\u00102J\u0011\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b4\u00105J\u001d\u00109\u001a\u00020!2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\u000e¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u000e¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b=\u0010-J\u0010\u0010>\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b>\u0010<J\u001a\u0010@\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\b@\u0010AR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010C\u0012\u0004\bE\u0010F\u001a\u0004\bD\u0010(R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010H\u0012\u0004\bJ\u0010F\u001a\u0004\bI\u0010-R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bK\u0010H\u0012\u0004\bM\u0010F\u001a\u0004\bL\u0010-R \u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bN\u0010H\u0012\u0004\bP\u0010F\u001a\u0004\bO\u0010-R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bQ\u0010,\u0012\u0004\bS\u0010F\u001a\u0004\bR\u00102R \u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bT\u0010C\u0012\u0004\bV\u0010F\u001a\u0004\bU\u0010(R \u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bW\u0010,\u0012\u0004\bY\u0010F\u001a\u0004\bX\u00102R \u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bC\u0010H\u0012\u0004\b[\u0010F\u001a\u0004\bZ\u0010-R \u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\\\u0010W\u0012\u0004\b^\u0010F\u001a\u0004\b]\u0010<R \u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b_\u0010C\u0012\u0004\ba\u0010F\u001a\u0004\b`\u0010(R \u0010\u0011\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bb\u0010,\u0012\u0004\bd\u0010F\u001a\u0004\bc\u00102R \u0010\u0012\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\be\u0010,\u0012\u0004\bg\u0010F\u001a\u0004\bf\u00102R \u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bh\u0010H\u0012\u0004\bj\u0010F\u001a\u0004\bi\u0010-R \u0010\u0014\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bk\u0010H\u0012\u0004\bm\u0010F\u001a\u0004\bl\u0010-R.\u0010u\u001a\u0004\u0018\u00010n2\b\u0010o\u001a\u0004\u0018\u00010n8F@BX\u0087\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u0012\u0004\bt\u0010F\u001a\u0004\br\u0010sR(\u0010\u0018\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bv\u0010W\u0012\u0004\bz\u0010F\u001a\u0004\bw\u0010<\"\u0004\bx\u0010y¨\u0006|"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItemV1;", "Landroid/os/Parcelable;", "LXv/d;", "", "chatId", "", "name", "description", "hostId", "", "accessiblePrevChat", "accessibleLogId", "membersInvitable", "status", "", "revision", "createAt", "memberRescueStatus", "warehouseKeyUpdateStatus", "warehouseBackupStatus", "permission", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJZLjava/lang/String;IJZZLjava/lang/String;Ljava/lang/String;)V", "seen0", "chatRoomMemberCount", "LQy0/T0;", "serializationConstructorMarker", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJZLjava/lang/String;IJZZLjava/lang/String;Ljava/lang/String;ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "b", "(Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItemV1;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "j0", "()Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "m", "()J", "other", "o0", "(LXv/d;)Z", "Z", "()Ljava/lang/String;", "Lkw/b;", "b0", "()Lkw/b;", "l0", "()Z", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "A", "()Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "C", "J", "getChatId", "getChatId$annotations", "()V", "D", "Ljava/lang/String;", "getName", "getName$annotations", "E", "getDescription", "getDescription$annotations", "F", "getHostId", "getHostId$annotations", "G", "getAccessiblePrevChat", "getAccessiblePrevChat$annotations", "H", "getAccessibleLogId", "getAccessibleLogId$annotations", "I", "getMembersInvitable", "getMembersInvitable$annotations", "getStatus", "getStatus$annotations", "K", "getRevision", "getRevision$annotations", "L", "getCreateAt", "getCreateAt$annotations", "M", "getMemberRescueStatus", "getMemberRescueStatus$annotations", "N", "getWarehouseKeyUpdateStatus", "getWarehouseKeyUpdateStatus$annotations", "O", "getWarehouseBackupStatus", "getWarehouseBackupStatus$annotations", "P", "getPermission", "getPermission$annotations", "Lhp/t;", "value", "Q", "Lhp/t;", "a", "()Lhp/t;", "getChatRoom$annotations", "chatRoom", "R", "getChatRoomMemberCount", "setChatRoomMemberCount", "(I)V", "getChatRoomMemberCount$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatItemV1 implements Parcelable, d {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final String description;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final String hostId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final boolean accessiblePrevChat;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final long accessibleLogId;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final boolean membersInvitable;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final String status;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public final int revision;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    public final long createAt;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    public final boolean memberRescueStatus;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final boolean warehouseKeyUpdateStatus;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    public final String warehouseBackupStatus;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
    public final String permission;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public C2730t chatRoom;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public int chatRoomMemberCount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int S = 8;
    public static final Parcelable.Creator<ChatItemV1> CREATOR = new b();

    /* JADX INFO: compiled from: ChatItemV1.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItemV1$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItemV1;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ChatItemV1> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ChatItemV1.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/warehouse/repository/api/response/ChatItemV1.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItemV1;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItemV1;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItemV1;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ChatItemV1> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.warehouse.repository.api.response.ChatItemV1", aVar, 15);
            j0.p("chatId", false);
            j0.p("name", false);
            j0.p("description", true);
            j0.p("hostId", false);
            j0.p("accessiblePrevChat", false);
            j0.p("accessibleLogId", false);
            j0.p("membersInvitable", false);
            j0.p("status", false);
            j0.p("revision", false);
            j0.p("createdAt", false);
            j0.p("memberRescueStatus", false);
            j0.p("warehouseKeyUpdateStatus", false);
            j0.p("warehouseBackupStatus", true);
            j0.p("permission", true);
            j0.p("chatRoomMemberCount", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatItemV1 deserialize(Decoder decoder) throws UnknownFieldException {
            String str;
            int i;
            int iE;
            String str2;
            String str3;
            boolean z;
            String str4;
            String str5;
            String strH;
            boolean z2;
            boolean z3;
            boolean z4;
            long j;
            int i2;
            long j2;
            long j3;
            char c;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i3 = 11;
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                String strH2 = cVarB.h(serialDescriptor, 1);
                String str6 = (String) cVarB.y(serialDescriptor, 2, Y0.a, (Object) null);
                String strH3 = cVarB.h(serialDescriptor, 3);
                boolean zC = cVarB.C(serialDescriptor, 4);
                long jD2 = cVarB.d(serialDescriptor, 5);
                boolean zC2 = cVarB.C(serialDescriptor, 6);
                String strH4 = cVarB.h(serialDescriptor, 7);
                int iE2 = cVarB.e(serialDescriptor, 8);
                long jD3 = cVarB.d(serialDescriptor, 9);
                boolean zC3 = cVarB.C(serialDescriptor, 10);
                boolean zC4 = cVarB.C(serialDescriptor, 11);
                String strH5 = cVarB.h(serialDescriptor, 12);
                str3 = strH3;
                strH = cVarB.h(serialDescriptor, 13);
                str = str6;
                iE = cVarB.e(serialDescriptor, 14);
                z = zC;
                z2 = zC4;
                z3 = zC3;
                str5 = strH5;
                str4 = strH4;
                z4 = zC2;
                j = jD2;
                i2 = iE2;
                j2 = jD3;
                str2 = strH2;
                j3 = jD;
                i = 32767;
            } else {
                int i4 = 14;
                boolean zC5 = false;
                boolean zC6 = false;
                boolean zC7 = false;
                boolean zC8 = false;
                int iE3 = 0;
                boolean z5 = true;
                String strH6 = null;
                String strH7 = null;
                String strH8 = null;
                String strH9 = null;
                long jD4 = 0;
                long jD5 = 0;
                long jD6 = 0;
                int i5 = 0;
                int iE4 = 0;
                String str7 = null;
                String strH10 = null;
                while (z5) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z5 = false;
                            i4 = 14;
                            break;
                        case 0:
                            c = 2;
                            jD6 = cVarB.d(serialDescriptor, 0);
                            i5 |= 1;
                            i4 = 14;
                            i3 = 11;
                            break;
                        case 1:
                            c = 2;
                            strH10 = cVarB.h(serialDescriptor, 1);
                            i5 |= 2;
                            i4 = 14;
                            i3 = 11;
                            break;
                        case 2:
                            c = 2;
                            str7 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str7);
                            i5 |= 4;
                            i4 = 14;
                            i3 = 11;
                            break;
                        case 3:
                            strH6 = cVarB.h(serialDescriptor, 3);
                            i5 |= 8;
                            i4 = 14;
                            break;
                        case 4:
                            zC5 = cVarB.C(serialDescriptor, 4);
                            i5 |= 16;
                            i4 = 14;
                            break;
                        case 5:
                            jD4 = cVarB.d(serialDescriptor, 5);
                            i5 |= 32;
                            i4 = 14;
                            break;
                        case 6:
                            zC8 = cVarB.C(serialDescriptor, 6);
                            i5 |= 64;
                            i4 = 14;
                            break;
                        case 7:
                            strH7 = cVarB.h(serialDescriptor, 7);
                            i5 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            i4 = 14;
                            break;
                        case 8:
                            iE3 = cVarB.e(serialDescriptor, 8);
                            i5 |= 256;
                            i4 = 14;
                            break;
                        case 9:
                            jD5 = cVarB.d(serialDescriptor, 9);
                            i5 |= 512;
                            i4 = 14;
                            break;
                        case 10:
                            zC7 = cVarB.C(serialDescriptor, 10);
                            i5 |= 1024;
                            i4 = 14;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            zC6 = cVarB.C(serialDescriptor, i3);
                            i5 |= 2048;
                            i4 = 14;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            strH8 = cVarB.h(serialDescriptor, 12);
                            i5 |= 4096;
                            i4 = 14;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            strH9 = cVarB.h(serialDescriptor, 13);
                            i5 |= 8192;
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            iE4 = cVarB.e(serialDescriptor, i4);
                            i5 |= Op.c.DELETED_ALL_CHAT_TYPE;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                str = str7;
                i = i5;
                iE = iE4;
                str2 = strH10;
                str3 = strH6;
                z = zC5;
                str4 = strH7;
                str5 = strH8;
                strH = strH9;
                z2 = zC6;
                z3 = zC7;
                z4 = zC8;
                j = jD4;
                i2 = iE3;
                j2 = jD5;
                j3 = jD6;
            }
            cVarB.c(serialDescriptor);
            return new ChatItemV1(i, j3, str2, str, str3, z, j, z4, str4, i2, j2, z3, z2, str5, strH, iE, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ChatItemV1 value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            ChatItemV1.b(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            i0 i0Var = i0.a;
            i iVar = i.a;
            X x = X.a;
            return new KSerializer[]{i0Var, kSerializer, kSerializerU, kSerializer, iVar, i0Var, iVar, kSerializer, x, i0Var, iVar, iVar, kSerializer, kSerializer, x};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: ChatItemV1.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<ChatItemV1> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChatItemV1 createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.j(parcel, "parcel");
            long j = parcel.readLong();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z5 = false;
            if (parcel.readInt() != 0) {
                z = false;
                z5 = true;
                z2 = true;
            } else {
                z = false;
                z2 = true;
            }
            long j2 = parcel.readLong();
            if (parcel.readInt() != 0) {
                z3 = z2;
            } else {
                z3 = z2;
                z2 = z;
            }
            String string4 = parcel.readString();
            int i = parcel.readInt();
            boolean z6 = z3;
            long j3 = parcel.readLong();
            if (parcel.readInt() != 0) {
                z4 = z6;
            } else {
                z4 = z6;
                z6 = z;
            }
            if (parcel.readInt() == 0) {
                z4 = z;
            }
            return new ChatItemV1(j, string, string2, string3, z5, j2, z2, string4, i, j3, z6, z4, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatItemV1[] newArray(int i) {
            return new ChatItemV1[i];
        }
    }

    public /* synthetic */ ChatItemV1(int i, long j, String str, String str2, String str3, boolean z, long j2, boolean z2, String str4, int i2, long j3, boolean z3, boolean z4, String str5, String str6, int i3, T0 t0) {
        if (4091 != (i & 4091)) {
            E0.b(i, 4091, a.a.getDescriptor());
        }
        this.chatId = j;
        this.name = str;
        if ((i & 4) == 0) {
            this.description = "";
        } else {
            this.description = str2;
        }
        this.hostId = str3;
        this.accessiblePrevChat = z;
        this.accessibleLogId = j2;
        this.membersInvitable = z2;
        this.status = str4;
        this.revision = i2;
        this.createAt = j3;
        this.memberRescueStatus = z3;
        this.warehouseKeyUpdateStatus = z4;
        this.warehouseBackupStatus = (i & 4096) == 0 ? "ON" : str5;
        if ((i & 8192) == 0) {
            this.permission = "";
        } else {
            this.permission = str6;
        }
        this.chatRoom = null;
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) != 0) {
            this.chatRoomMemberCount = i3;
        } else {
            C2730t c2730tA = a();
            this.chatRoomMemberCount = c2730tA != null ? c2730tA.S() : 1;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void b(ChatItemV1 self, Py0.d output, SerialDescriptor serialDesc) {
        output.s(serialDesc, 0, self.chatId);
        output.n(serialDesc, 1, self.name);
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.description, "")) {
            output.z(serialDesc, 2, Y0.a, self.description);
        }
        output.n(serialDesc, 3, self.hostId);
        output.m(serialDesc, 4, self.accessiblePrevChat);
        output.s(serialDesc, 5, self.accessibleLogId);
        output.m(serialDesc, 6, self.membersInvitable);
        output.n(serialDesc, 7, self.status);
        output.l(serialDesc, 8, self.revision);
        output.s(serialDesc, 9, self.createAt);
        output.m(serialDesc, 10, self.memberRescueStatus);
        output.m(serialDesc, 11, self.warehouseKeyUpdateStatus);
        if (output.o(serialDesc, 12) || !Intrinsics.e(self.warehouseBackupStatus, "ON")) {
            output.n(serialDesc, 12, self.warehouseBackupStatus);
        }
        if (output.o(serialDesc, 13) || !Intrinsics.e(self.permission, "")) {
            output.n(serialDesc, 13, self.permission);
        }
        if (!output.o(serialDesc, 14)) {
            int i = self.chatRoomMemberCount;
            C2730t c2730tA = self.a();
            if (i == (c2730tA != null ? c2730tA.S() : 1)) {
                return;
            }
        }
        output.l(serialDesc, 14, self.chatRoomMemberCount);
    }

    @Override // Xv.d
    public ContentIdentifier A() {
        return null;
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: Z */
    public String getId() {
        return "";
    }

    public final C2730t a() {
        if (this.chatRoom == null) {
            this.chatRoom = C2603J0.INSTANCE.j().d0(this.chatId);
        }
        return this.chatRoom;
    }

    @Override // Xv.d
    public kw.b b0() {
        return kw.b.UNDEFINED;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatItemV1)) {
            return false;
        }
        ChatItemV1 chatItemV1 = (ChatItemV1) other;
        return this.chatId == chatItemV1.chatId && Intrinsics.e(this.name, chatItemV1.name) && Intrinsics.e(this.description, chatItemV1.description) && Intrinsics.e(this.hostId, chatItemV1.hostId) && this.accessiblePrevChat == chatItemV1.accessiblePrevChat && this.accessibleLogId == chatItemV1.accessibleLogId && this.membersInvitable == chatItemV1.membersInvitable && Intrinsics.e(this.status, chatItemV1.status) && this.revision == chatItemV1.revision && this.createAt == chatItemV1.createAt && this.memberRescueStatus == chatItemV1.memberRescueStatus && this.warehouseKeyUpdateStatus == chatItemV1.warehouseKeyUpdateStatus && Intrinsics.e(this.warehouseBackupStatus, chatItemV1.warehouseBackupStatus) && Intrinsics.e(this.permission, chatItemV1.permission);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.chatId) * 31) + this.name.hashCode()) * 31;
        String str = this.description;
        return ((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.hostId.hashCode()) * 31) + Boolean.hashCode(this.accessiblePrevChat)) * 31) + Long.hashCode(this.accessibleLogId)) * 31) + Boolean.hashCode(this.membersInvitable)) * 31) + this.status.hashCode()) * 31) + Integer.hashCode(this.revision)) * 31) + Long.hashCode(this.createAt)) * 31) + Boolean.hashCode(this.memberRescueStatus)) * 31) + Boolean.hashCode(this.warehouseKeyUpdateStatus)) * 31) + this.warehouseBackupStatus.hashCode()) * 31) + this.permission.hashCode();
    }

    @Override // Xv.d
    public WarehouseKey j0() {
        return new WarehouseKey(String.valueOf(this.chatId), this.chatId);
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: l0 */
    public boolean getBookmarked() {
        return false;
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: m, reason: from getter */
    public long getCreateAt() {
        return this.createAt;
    }

    @Override // Xv.d
    public boolean o0(d other) {
        Intrinsics.j(other, "other");
        return (other instanceof ChatItem) && Intrinsics.e(other, this);
    }

    public String toString() {
        return "ChatItemV1(chatId=" + this.chatId + ", name=" + this.name + ", description=" + this.description + ", hostId=" + this.hostId + ", accessiblePrevChat=" + this.accessiblePrevChat + ", accessibleLogId=" + this.accessibleLogId + ", membersInvitable=" + this.membersInvitable + ", status=" + this.status + ", revision=" + this.revision + ", createAt=" + this.createAt + ", memberRescueStatus=" + this.memberRescueStatus + ", warehouseKeyUpdateStatus=" + this.warehouseKeyUpdateStatus + ", warehouseBackupStatus=" + this.warehouseBackupStatus + ", permission=" + this.permission + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeLong(this.chatId);
        dest.writeString(this.name);
        dest.writeString(this.description);
        dest.writeString(this.hostId);
        dest.writeInt(this.accessiblePrevChat ? 1 : 0);
        dest.writeLong(this.accessibleLogId);
        dest.writeInt(this.membersInvitable ? 1 : 0);
        dest.writeString(this.status);
        dest.writeInt(this.revision);
        dest.writeLong(this.createAt);
        dest.writeInt(this.memberRescueStatus ? 1 : 0);
        dest.writeInt(this.warehouseKeyUpdateStatus ? 1 : 0);
        dest.writeString(this.warehouseBackupStatus);
        dest.writeString(this.permission);
    }

    public ChatItemV1(long j, String str, String str2, String str3, boolean z, long j2, boolean z2, String str4, int i, long j3, boolean z3, boolean z4, String str5, String str6) {
        Intrinsics.j(str, "name");
        Intrinsics.j(str3, "hostId");
        Intrinsics.j(str4, "status");
        Intrinsics.j(str5, "warehouseBackupStatus");
        Intrinsics.j(str6, "permission");
        this.chatId = j;
        this.name = str;
        this.description = str2;
        this.hostId = str3;
        this.accessiblePrevChat = z;
        this.accessibleLogId = j2;
        this.membersInvitable = z2;
        this.status = str4;
        this.revision = i;
        this.createAt = j3;
        this.memberRescueStatus = z3;
        this.warehouseKeyUpdateStatus = z4;
        this.warehouseBackupStatus = str5;
        this.permission = str6;
        C2730t c2730tA = a();
        this.chatRoomMemberCount = c2730tA != null ? c2730tA.S() : 1;
    }
}
