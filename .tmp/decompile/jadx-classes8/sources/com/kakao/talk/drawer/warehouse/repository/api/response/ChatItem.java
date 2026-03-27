package com.kakao.talk.drawer.warehouse.repository.api.response;

import My0.o;
import My0.p;
import Py0.c;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.f;
import Qy0.i;
import Qy0.i0;
import Xv.d;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.drawer.warehouse.model.WarehouseKey;
import com.kakao.talk.drawer.warehouse.repository.api.data.ContentIdentifier;
import com.kakao.talk.drawer.warehouse.repository.api.data.Permission;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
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

/* JADX INFO: compiled from: ChatItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u0086\u00012\u00020\u00012\u00020\u0002:\u0004\u0087\u0001\u0086\u0001B\u00ad\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0004\b\u001a\u0010\u001bBË\u0001\b\u0010\u0012\u0006\u0010\u001c\u001a\u00020\r\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015\u0012\u0006\u0010\u001d\u001a\u00020\r\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001a\u0010 J'\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0003H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u00107J\u0011\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b9\u0010:J\u001d\u0010>\u001a\u00020&2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\r¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\r¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\bB\u00102J\u0010\u0010C\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bC\u0010AJ\u001a\u0010E\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010DHÖ\u0003¢\u0006\u0004\bE\u0010FR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010H\u0012\u0004\bJ\u0010K\u001a\u0004\bI\u0010-R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bL\u0010M\u0012\u0004\bO\u0010K\u001a\u0004\bN\u00102R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bP\u0010M\u0012\u0004\bR\u0010K\u001a\u0004\bQ\u00102R \u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bS\u0010M\u0012\u0004\bU\u0010K\u001a\u0004\bT\u00102R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bV\u00101\u0012\u0004\bX\u0010K\u001a\u0004\bW\u00107R \u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bY\u0010H\u0012\u0004\b[\u0010K\u001a\u0004\bZ\u0010-R \u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\\\u0010M\u0012\u0004\b^\u0010K\u001a\u0004\b]\u00102R \u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bH\u0010\\\u0012\u0004\b_\u0010K\u001a\u0004\bH\u0010AR \u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b`\u0010H\u0012\u0004\bb\u0010K\u001a\u0004\ba\u0010-R \u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b]\u00101\u0012\u0004\bd\u0010K\u001a\u0004\bc\u00107R \u0010\u0011\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\be\u00101\u0012\u0004\bg\u0010K\u001a\u0004\bf\u00107R \u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bh\u0010M\u0012\u0004\bi\u0010K\u001a\u0004\be\u00102R \u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bj\u0010k\u0012\u0004\bn\u0010K\u001a\u0004\bl\u0010mR&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bf\u0010o\u0012\u0004\bq\u0010K\u001a\u0004\b`\u0010pR\"\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\br\u0010M\u0012\u0004\bs\u0010K\u001a\u0004\bL\u00102R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bt\u0010u\u0012\u0004\bw\u0010K\u001a\u0004\bV\u0010vR&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010o\u0012\u0004\bx\u0010K\u001a\u0004\bY\u0010pR/\u0010\u0080\u0001\u001a\u0004\u0018\u00010y2\b\u0010z\u001a\u0004\u0018\u00010y8F@BX\u0087\u000e¢\u0006\u0012\n\u0004\b{\u0010|\u0012\u0004\b\u007f\u0010K\u001a\u0004\b}\u0010~R-\u0010\u001d\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u001d\n\u0005\b\u0081\u0001\u0010\\\u0012\u0005\b\u0085\u0001\u0010K\u001a\u0005\b\u0082\u0001\u0010A\"\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItem;", "Landroid/os/Parcelable;", "LXv/d;", "", "chatId", "", "name", "description", "hostId", "", "accessiblePrevChat", "accessibleLogId", "status", "", "revision", "createAt", "memberRescueStatus", "warehouseKeyUpdateStatus", "warehouseBackupStatus", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/Permission;", "permission", "", "staff", "pinCode", "pinCodeExpiredAt", "restrictions", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJLjava/lang/String;IJZZLjava/lang/String;Lcom/kakao/talk/drawer/warehouse/repository/api/data/Permission;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;)V", "seen0", "chatRoomMemberCount", "LQy0/T0;", "serializationConstructorMarker", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJLjava/lang/String;IJZZLjava/lang/String;Lcom/kakao/talk/drawer/warehouse/repository/api/data/Permission;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "S", "(Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItem;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "j0", "()Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "m", "()J", "other", "o0", "(LXv/d;)Z", "Z", "()Ljava/lang/String;", "Lkw/b;", "b0", "()Lkw/b;", "l0", "()Z", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "A", "()Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "C", "J", "h", "getChatId$annotations", "()V", "D", "Ljava/lang/String;", "getName", "getName$annotations", "E", "getDescription", "getDescription$annotations", "F", "u", "getHostId$annotations", "G", "c", "getAccessiblePrevChat$annotations", "H", "b", "getAccessibleLogId$annotations", "I", "L", "getStatus$annotations", "getRevision$annotations", "K", "q", "getCreateAt$annotations", "v", "getMemberRescueStatus$annotations", "M", "P", "getWarehouseKeyUpdateStatus$annotations", "N", "getWarehouseBackupStatus$annotations", "O", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/Permission;", "x", "()Lcom/kakao/talk/drawer/warehouse/repository/api/data/Permission;", "getPermission$annotations", "Ljava/util/List;", "()Ljava/util/List;", "getStaff$annotations", "Q", "getPinCode$annotations", "R", "Ljava/lang/Long;", "()Ljava/lang/Long;", "getPinCodeExpiredAt$annotations", "getRestrictions$annotations", "Lhp/t;", "value", "T", "Lhp/t;", "i", "()Lhp/t;", "getChatRoom$annotations", "chatRoom", "U", "l", "setChatRoomMemberCount", "(I)V", "getChatRoomMemberCount$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatItem implements Parcelable, d {

    @JvmField
    public static final KSerializer<Object>[] W;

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
    public final String status;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final int revision;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public final long createAt;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    public final boolean memberRescueStatus;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    public final boolean warehouseKeyUpdateStatus;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final String warehouseBackupStatus;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    public final Permission permission;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
    public final List<String> staff;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata and from toString */
    public final String pinCode;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata and from toString */
    public final Long pinCodeExpiredAt;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata and from toString */
    public final List<String> restrictions;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public C2730t chatRoom;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public int chatRoomMemberCount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int V = 8;
    public static final Parcelable.Creator<ChatItem> CREATOR = new b();

    /* JADX INFO: compiled from: ChatItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItem;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ChatItem> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ChatItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/warehouse/repository/api/response/ChatItem.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ChatItem> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.warehouse.repository.api.response.ChatItem", aVar, 18);
            j0.p("chatId", false);
            j0.p("name", false);
            j0.p("description", true);
            j0.p("hostId", false);
            j0.p("accessiblePrevChat", false);
            j0.p("accessibleLogId", false);
            j0.p("status", false);
            j0.p("revision", false);
            j0.p("createdAt", false);
            j0.p("memberRescueStatus", false);
            j0.p("warehouseKeyUpdateStatus", false);
            j0.p("warehouseBackupStatus", true);
            j0.p("permission", false);
            j0.p("staff", true);
            j0.p("pinCode", true);
            j0.p("pinCodeExpiredAt", true);
            j0.p("restrictions", true);
            j0.p("chatRoomMemberCount", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatItem deserialize(Decoder decoder) throws UnknownFieldException {
            boolean z;
            String str;
            Permission permission;
            String str2;
            int i;
            int iE;
            List list;
            Long l;
            List list2;
            String str3;
            String str4;
            String str5;
            String str6;
            boolean z2;
            boolean z3;
            int i2;
            long j;
            long j2;
            long j3;
            int i3;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = ChatItem.W;
            int i4 = 10;
            int i5 = 0;
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                String strH = cVarB.h(serialDescriptor, 1);
                Y0 y0 = Y0.a;
                String str7 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                String strH2 = cVarB.h(serialDescriptor, 3);
                boolean zC = cVarB.C(serialDescriptor, 4);
                long jD2 = cVarB.d(serialDescriptor, 5);
                String strH3 = cVarB.h(serialDescriptor, 6);
                int iE2 = cVarB.e(serialDescriptor, 7);
                long jD3 = cVarB.d(serialDescriptor, 8);
                boolean zC2 = cVarB.C(serialDescriptor, 9);
                boolean zC3 = cVarB.C(serialDescriptor, 10);
                String strH4 = cVarB.h(serialDescriptor, 11);
                Permission permission2 = (Permission) cVarB.s(serialDescriptor, 12, Permission.a.a, (Object) null);
                List list3 = (List) cVarB.s(serialDescriptor, 13, cVarArr[13], (Object) null);
                String str8 = (String) cVarB.y(serialDescriptor, 14, y0, (Object) null);
                l = (Long) cVarB.y(serialDescriptor, 15, i0.a, (Object) null);
                list = (List) cVarB.s(serialDescriptor, 16, cVarArr[16], (Object) null);
                str = str8;
                z = zC;
                str2 = str7;
                iE = cVarB.e(serialDescriptor, 17);
                str4 = strH2;
                i = 262143;
                z2 = zC3;
                z3 = zC2;
                i2 = iE2;
                str5 = strH3;
                j = jD2;
                str6 = strH4;
                list2 = list3;
                permission = permission2;
                str3 = strH;
                j2 = jD;
                j3 = jD3;
            } else {
                int i6 = 17;
                boolean z4 = true;
                boolean zC4 = false;
                boolean zC5 = false;
                boolean zC6 = false;
                int iE3 = 0;
                String str9 = null;
                Permission permission3 = null;
                String str10 = null;
                List list4 = null;
                Long l2 = null;
                List list5 = null;
                String strH5 = null;
                String strH6 = null;
                String strH7 = null;
                long jD4 = 0;
                long jD5 = 0;
                long jD6 = 0;
                int iE4 = 0;
                String strH8 = null;
                while (z4) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z4 = false;
                            i6 = 17;
                            break;
                        case 0:
                            jD5 = cVarB.d(serialDescriptor, 0);
                            i5 |= 1;
                            i6 = 17;
                            i4 = 10;
                            break;
                        case 1:
                            strH8 = cVarB.h(serialDescriptor, 1);
                            i5 |= 2;
                            i6 = 17;
                            i4 = 10;
                            break;
                        case 2:
                            str10 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str10);
                            i5 |= 4;
                            i6 = 17;
                            i4 = 10;
                            break;
                        case 3:
                            strH5 = cVarB.h(serialDescriptor, 3);
                            i5 |= 8;
                            i6 = 17;
                            break;
                        case 4:
                            i5 |= 16;
                            zC4 = cVarB.C(serialDescriptor, 4);
                            i6 = 17;
                            break;
                        case 5:
                            jD4 = cVarB.d(serialDescriptor, 5);
                            i5 |= 32;
                            i6 = 17;
                            break;
                        case 6:
                            strH6 = cVarB.h(serialDescriptor, 6);
                            i5 |= 64;
                            i6 = 17;
                            break;
                        case 7:
                            iE3 = cVarB.e(serialDescriptor, 7);
                            i5 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            i6 = 17;
                            break;
                        case 8:
                            jD6 = cVarB.d(serialDescriptor, 8);
                            i5 |= 256;
                            i6 = 17;
                            break;
                        case 9:
                            zC6 = cVarB.C(serialDescriptor, 9);
                            i5 |= 512;
                            i6 = 17;
                            break;
                        case 10:
                            zC5 = cVarB.C(serialDescriptor, i4);
                            i5 |= 1024;
                            i6 = 17;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            strH7 = cVarB.h(serialDescriptor, 11);
                            i5 |= 2048;
                            i6 = 17;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            permission3 = (Permission) cVarB.s(serialDescriptor, 12, Permission.a.a, permission3);
                            i5 |= 4096;
                            i6 = 17;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            list5 = (List) cVarB.s(serialDescriptor, 13, cVarArr[13], list5);
                            i5 |= 8192;
                            i6 = 17;
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            str9 = (String) cVarB.y(serialDescriptor, 14, Y0.a, str9);
                            i5 |= Op.c.DELETED_ALL_CHAT_TYPE;
                            i6 = 17;
                            break;
                        case 15:
                            l2 = (Long) cVarB.y(serialDescriptor, 15, i0.a, l2);
                            i3 = Op.c.OPENLINK_ILLEGAL_BLIND;
                            i5 |= i3;
                            i6 = 17;
                            break;
                        case 16:
                            list4 = (List) cVarB.s(serialDescriptor, 16, cVarArr[16], list4);
                            i3 = 65536;
                            i5 |= i3;
                            i6 = 17;
                            break;
                        case 17:
                            iE4 = cVarB.e(serialDescriptor, i6);
                            i5 |= 131072;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                z = zC4;
                str = str9;
                permission = permission3;
                str2 = str10;
                i = i5;
                iE = iE4;
                list = list4;
                l = l2;
                list2 = list5;
                str3 = strH8;
                str4 = strH5;
                str5 = strH6;
                str6 = strH7;
                z2 = zC5;
                z3 = zC6;
                i2 = iE3;
                j = jD4;
                j2 = jD5;
                j3 = jD6;
            }
            cVarB.c(serialDescriptor);
            return new ChatItem(i, j2, str3, str2, str4, z, j, str5, i2, j3, z3, z2, str6, permission, list2, str, l, list, iE, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ChatItem value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            ChatItem.S(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = ChatItem.W;
            KSerializer<?> kSerializer = i0.a;
            KSerializer<?> kSerializer2 = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer2);
            KSerializer<?> kSerializer3 = kSerializerArr[13];
            KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer2);
            KSerializer<?> kSerializerU3 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializer4 = kSerializerArr[16];
            i iVar = i.a;
            X x = X.a;
            return new KSerializer[]{kSerializer, kSerializer2, kSerializerU, kSerializer2, iVar, kSerializer, kSerializer2, x, kSerializer, iVar, iVar, kSerializer2, Permission.a.a, kSerializer3, kSerializerU2, kSerializerU3, kSerializer4, x};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: ChatItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<ChatItem> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChatItem createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.j(parcel, "parcel");
            long j = parcel.readLong();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z4 = false;
            if (parcel.readInt() != 0) {
                z = false;
                z4 = true;
                z2 = true;
            } else {
                z = false;
                z2 = true;
            }
            long j2 = parcel.readLong();
            boolean z5 = z2;
            String string4 = parcel.readString();
            int i = parcel.readInt();
            boolean z6 = z5;
            long j3 = parcel.readLong();
            if (parcel.readInt() != 0) {
                z3 = z6;
            } else {
                z3 = z6;
                z6 = z;
            }
            if (parcel.readInt() == 0) {
                z3 = z;
            }
            return new ChatItem(j, string, string2, string3, z4, j2, string4, i, j3, z6, z3, parcel.readString(), Permission.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatItem[] newArray(int i) {
            return new ChatItem[i];
        }
    }

    static {
        Y0 y0 = Y0.a;
        W = new KSerializer[]{null, null, null, null, null, null, null, null, null, null, null, null, null, new f<>(y0), null, null, new f<>(y0), null};
    }

    public /* synthetic */ ChatItem(int i, long j, String str, String str2, String str3, boolean z, long j2, String str4, int i2, long j3, boolean z2, boolean z3, String str5, Permission permission, List list, String str6, Long l, List list2, int i3, T0 t0) {
        if (6139 != (i & 6139)) {
            E0.b(i, 6139, a.a.getDescriptor());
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
        this.status = str4;
        this.revision = i2;
        this.createAt = j3;
        this.memberRescueStatus = z2;
        this.warehouseKeyUpdateStatus = z3;
        this.warehouseBackupStatus = (i & 2048) == 0 ? "ON" : str5;
        this.permission = permission;
        this.staff = (i & 8192) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.pinCode = null;
        } else {
            this.pinCode = str6;
        }
        if ((32768 & i) == 0) {
            this.pinCodeExpiredAt = null;
        } else {
            this.pinCodeExpiredAt = l;
        }
        this.restrictions = (65536 & i) == 0 ? CollectionsKt.emptyList() : list2;
        this.chatRoom = null;
        if ((i & 131072) != 0) {
            this.chatRoomMemberCount = i3;
        } else {
            C2730t c2730tI = i();
            this.chatRoomMemberCount = c2730tI != null ? c2730tI.S() : 1;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void S(ChatItem self, Py0.d output, SerialDescriptor serialDesc) {
        p[] pVarArr = W;
        output.s(serialDesc, 0, self.chatId);
        output.n(serialDesc, 1, self.name);
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.description, "")) {
            output.z(serialDesc, 2, Y0.a, self.description);
        }
        output.n(serialDesc, 3, self.hostId);
        output.m(serialDesc, 4, self.accessiblePrevChat);
        output.s(serialDesc, 5, self.accessibleLogId);
        output.n(serialDesc, 6, self.status);
        output.l(serialDesc, 7, self.revision);
        output.s(serialDesc, 8, self.createAt);
        output.m(serialDesc, 9, self.memberRescueStatus);
        output.m(serialDesc, 10, self.warehouseKeyUpdateStatus);
        if (output.o(serialDesc, 11) || !Intrinsics.e(self.warehouseBackupStatus, "ON")) {
            output.n(serialDesc, 11, self.warehouseBackupStatus);
        }
        output.B(serialDesc, 12, Permission.a.a, self.permission);
        if (output.o(serialDesc, 13) || !Intrinsics.e(self.staff, CollectionsKt.emptyList())) {
            output.B(serialDesc, 13, pVarArr[13], self.staff);
        }
        if (output.o(serialDesc, 14) || self.pinCode != null) {
            output.z(serialDesc, 14, Y0.a, self.pinCode);
        }
        if (output.o(serialDesc, 15) || self.pinCodeExpiredAt != null) {
            output.z(serialDesc, 15, i0.a, self.pinCodeExpiredAt);
        }
        if (output.o(serialDesc, 16) || !Intrinsics.e(self.restrictions, CollectionsKt.emptyList())) {
            output.B(serialDesc, 16, pVarArr[16], self.restrictions);
        }
        if (!output.o(serialDesc, 17)) {
            int i = self.chatRoomMemberCount;
            C2730t c2730tI = self.i();
            if (i == (c2730tI != null ? c2730tI.S() : 1)) {
                return;
            }
        }
        output.l(serialDesc, 17, self.chatRoomMemberCount);
    }

    @Override // Xv.d
    public ContentIdentifier A() {
        return null;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getPinCode() {
        return this.pinCode;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final Long getPinCodeExpiredAt() {
        return this.pinCodeExpiredAt;
    }

    public final List<String> H() {
        return this.restrictions;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final int getRevision() {
        return this.revision;
    }

    public final List<String> K() {
        return this.staff;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final String getWarehouseBackupStatus() {
        return this.warehouseBackupStatus;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final boolean getWarehouseKeyUpdateStatus() {
        return this.warehouseKeyUpdateStatus;
    }

    @Override // Xv.d
    /* JADX INFO: renamed from: Z */
    public String getId() {
        return "";
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getAccessibleLogId() {
        return this.accessibleLogId;
    }

    @Override // Xv.d
    public kw.b b0() {
        return kw.b.UNDEFINED;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getAccessiblePrevChat() {
        return this.accessiblePrevChat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatItem)) {
            return false;
        }
        ChatItem chatItem = (ChatItem) other;
        return this.chatId == chatItem.chatId && Intrinsics.e(this.name, chatItem.name) && Intrinsics.e(this.description, chatItem.description) && Intrinsics.e(this.hostId, chatItem.hostId) && this.accessiblePrevChat == chatItem.accessiblePrevChat && this.accessibleLogId == chatItem.accessibleLogId && Intrinsics.e(this.status, chatItem.status) && this.revision == chatItem.revision && this.createAt == chatItem.createAt && this.memberRescueStatus == chatItem.memberRescueStatus && this.warehouseKeyUpdateStatus == chatItem.warehouseKeyUpdateStatus && Intrinsics.e(this.warehouseBackupStatus, chatItem.warehouseBackupStatus) && Intrinsics.e(this.permission, chatItem.permission) && Intrinsics.e(this.staff, chatItem.staff) && Intrinsics.e(this.pinCode, chatItem.pinCode) && Intrinsics.e(this.pinCodeExpiredAt, chatItem.pinCodeExpiredAt) && Intrinsics.e(this.restrictions, chatItem.restrictions);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.chatId) * 31) + this.name.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.hostId.hashCode()) * 31) + Boolean.hashCode(this.accessiblePrevChat)) * 31) + Long.hashCode(this.accessibleLogId)) * 31) + this.status.hashCode()) * 31) + Integer.hashCode(this.revision)) * 31) + Long.hashCode(this.createAt)) * 31) + Boolean.hashCode(this.memberRescueStatus)) * 31) + Boolean.hashCode(this.warehouseKeyUpdateStatus)) * 31) + this.warehouseBackupStatus.hashCode()) * 31) + this.permission.hashCode()) * 31) + this.staff.hashCode()) * 31;
        String str2 = this.pinCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.pinCodeExpiredAt;
        return ((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31) + this.restrictions.hashCode();
    }

    public final C2730t i() {
        if (this.chatRoom == null) {
            this.chatRoom = C2603J0.INSTANCE.j().d0(this.chatId);
        }
        return this.chatRoom;
    }

    @Override // Xv.d
    public WarehouseKey j0() {
        return new WarehouseKey(String.valueOf(this.chatId), this.chatId);
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getChatRoomMemberCount() {
        return this.chatRoomMemberCount;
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

    public final long q() {
        return this.createAt;
    }

    public String toString() {
        return "ChatItem(chatId=" + this.chatId + ", name=" + this.name + ", description=" + this.description + ", hostId=" + this.hostId + ", accessiblePrevChat=" + this.accessiblePrevChat + ", accessibleLogId=" + this.accessibleLogId + ", status=" + this.status + ", revision=" + this.revision + ", createAt=" + this.createAt + ", memberRescueStatus=" + this.memberRescueStatus + ", warehouseKeyUpdateStatus=" + this.warehouseKeyUpdateStatus + ", warehouseBackupStatus=" + this.warehouseBackupStatus + ", permission=" + this.permission + ", staff=" + this.staff + ", pinCode=" + this.pinCode + ", pinCodeExpiredAt=" + this.pinCodeExpiredAt + ", restrictions=" + this.restrictions + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getHostId() {
        return this.hostId;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getMemberRescueStatus() {
        return this.memberRescueStatus;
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
        dest.writeString(this.status);
        dest.writeInt(this.revision);
        dest.writeLong(this.createAt);
        dest.writeInt(this.memberRescueStatus ? 1 : 0);
        dest.writeInt(this.warehouseKeyUpdateStatus ? 1 : 0);
        dest.writeString(this.warehouseBackupStatus);
        this.permission.writeToParcel(dest, flags);
        dest.writeStringList(this.staff);
        dest.writeString(this.pinCode);
        Long l = this.pinCodeExpiredAt;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeStringList(this.restrictions);
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final Permission getPermission() {
        return this.permission;
    }

    public ChatItem(long j, String str, String str2, String str3, boolean z, long j2, String str4, int i, long j3, boolean z2, boolean z3, String str5, Permission permission, List<String> list, String str6, Long l, List<String> list2) {
        Intrinsics.j(str, "name");
        Intrinsics.j(str3, "hostId");
        Intrinsics.j(str4, "status");
        Intrinsics.j(str5, "warehouseBackupStatus");
        Intrinsics.j(permission, "permission");
        Intrinsics.j(list, "staff");
        Intrinsics.j(list2, "restrictions");
        this.chatId = j;
        this.name = str;
        this.description = str2;
        this.hostId = str3;
        this.accessiblePrevChat = z;
        this.accessibleLogId = j2;
        this.status = str4;
        this.revision = i;
        this.createAt = j3;
        this.memberRescueStatus = z2;
        this.warehouseKeyUpdateStatus = z3;
        this.warehouseBackupStatus = str5;
        this.permission = permission;
        this.staff = list;
        this.pinCode = str6;
        this.pinCodeExpiredAt = l;
        this.restrictions = list2;
        C2730t c2730tI = i();
        this.chatRoomMemberCount = c2730tI != null ? c2730tI.S() : 1;
    }
}
