package com.kakao.talk.core.user.data.remote.model;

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
import Ry0.E;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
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
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: UserDto.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bH\b\u0087\b\u0018\u0000 p2\u00020\u0001:\u00023pBý\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J'\u0010*\u001a\u00020)2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00101\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u00108\u001a\u0004\b5\u00106R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u00104\u0012\u0004\b:\u00108\u001a\u0004\b9\u00106R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010<\u0012\u0004\b>\u00108\u001a\u0004\b=\u0010/R \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b?\u0010<\u0012\u0004\bA\u00108\u001a\u0004\b@\u0010/R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010C\u0012\u0004\bF\u00108\u001a\u0004\bD\u0010ER \u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010C\u0012\u0004\bI\u00108\u001a\u0004\bH\u0010ER \u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bJ\u0010K\u0012\u0004\bM\u00108\u001a\u0004\bL\u0010-R \u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bN\u0010K\u0012\u0004\bP\u00108\u001a\u0004\bO\u0010-R \u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bQ\u00104\u0012\u0004\bS\u00108\u001a\u0004\bR\u00106R \u0010\u0010\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bH\u0010K\u0012\u0004\bU\u00108\u001a\u0004\bT\u0010-R \u0010\u0011\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bL\u0010K\u0012\u0004\bV\u00108\u001a\u0004\bN\u0010-R \u0010\u0012\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bW\u0010K\u0012\u0004\bX\u00108\u001a\u0004\bW\u0010-R \u0010\u0013\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bY\u0010K\u0012\u0004\bZ\u00108\u001a\u0004\bY\u0010-R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bT\u0010[\u0012\u0004\b]\u00108\u001a\u0004\b;\u0010\\R\"\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b^\u0010K\u0012\u0004\b`\u00108\u001a\u0004\b_\u0010-R\"\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bR\u0010K\u0012\u0004\ba\u00108\u001a\u0004\b3\u0010-R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bO\u0010b\u0012\u0004\bd\u00108\u001a\u0004\b?\u0010cR\"\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\be\u0010f\u0012\u0004\bi\u00108\u001a\u0004\bg\u0010hR\"\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010K\u0012\u0004\bj\u00108\u001a\u0004\bJ\u0010-R\"\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010f\u0012\u0004\bk\u00108\u001a\u0004\bB\u0010hR\"\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u0010f\u0012\u0004\bl\u00108\u001a\u0004\bQ\u0010hR\"\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010f\u0012\u0004\bm\u00108\u001a\u0004\be\u0010hR\"\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b_\u0010f\u0012\u0004\bn\u00108\u001a\u0004\b^\u0010hR\"\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bg\u0010f\u0012\u0004\bo\u00108\u001a\u0004\bG\u0010h¨\u0006q"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "", "", "seen0", "", "userId", "accountId", "userType", "type", "", "suspended", "memorial", "", "nickName", "statusMessage", "screenToken", "profileImageUrl", "fullProfileImageUrl", "originalProfileImageUrl", "phoneNumber", "directChatId", "uuid", "accessPermit", "Lkotlinx/serialization/json/JsonObject;", "ext", "verifiedCreator", "friendNickName", "favorite", "hidden", "suspectedImpostor", "purged", "feedHidden", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(IJJIIZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "y", "(Lcom/kakao/talk/core/user/data/remote/model/UserDto;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "u", "()J", "getUserId$annotations", "()V", "b", "getAccountId$annotations", "c", "I", "v", "getUserType$annotations", "d", "t", "getType$annotations", "e", "Z", "s", "()Z", "getSuspended$annotations", "f", "j", "getMemorial$annotations", "g", "Ljava/lang/String;", "k", "getNickName$annotations", "h", "q", "getStatusMessage$annotations", "i", "p", "getScreenToken$annotations", "n", "getProfileImageUrl$annotations", "getFullProfileImageUrl$annotations", "l", "getOriginalProfileImageUrl$annotations", "m", "getPhoneNumber$annotations", "Ljava/lang/Long;", "()Ljava/lang/Long;", "getDirectChatId$annotations", "o", "w", "getUuid$annotations", "getAccessPermit$annotations", "Lkotlinx/serialization/json/JsonObject;", "()Lkotlinx/serialization/json/JsonObject;", "getExt$annotations", "r", "Ljava/lang/Boolean;", "x", "()Ljava/lang/Boolean;", "getVerifiedCreator$annotations", "getFriendNickName$annotations", "getFavorite$annotations", "getHidden$annotations", "getSuspectedImpostor$annotations", "getPurged$annotations", "getFeedHidden$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int y = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long accountId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int userType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean suspended;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean memorial;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String nickName;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String statusMessage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final long screenToken;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String fullProfileImageUrl;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final String originalProfileImageUrl;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final String phoneNumber;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Long directChatId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final String uuid;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final String accessPermit;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final JsonObject ext;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final Boolean verifiedCreator;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final String friendNickName;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final Boolean favorite;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final Boolean hidden;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final Boolean suspectedImpostor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final Boolean purged;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public final Boolean feedHidden;

    /* JADX INFO: compiled from: UserDto.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/UserDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UserDto> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: UserDto.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/user/data/remote/model/UserDto.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/user/data/remote/model/UserDto;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<UserDto> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.core.user.data.remote.model.UserDto", aVar, 24);
            j0.p("userId", false);
            j0.p("accountId", false);
            j0.p("userType", false);
            j0.p("type", false);
            j0.p("suspended", false);
            j0.p("memorial", false);
            j0.p("nickName", false);
            j0.p("statusMessage", false);
            j0.p("screenToken", false);
            j0.p("profileImageUrl", false);
            j0.p("fullProfileImageUrl", false);
            j0.p("originalProfileImageUrl", false);
            j0.p("phoneNumber", false);
            j0.p("directChatId", true);
            j0.p("UUID", true);
            j0.p("accessPermit", true);
            j0.p("ext", true);
            j0.p("verifiedCreator", true);
            j0.p("friendNickName", true);
            j0.p("favorite", true);
            j0.p("hidden", true);
            j0.p("suspectedImpostor", true);
            j0.p("purged", true);
            j0.p("feedHidden", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final UserDto deserialize(Decoder decoder) throws UnknownFieldException {
            JsonObject jsonObject;
            Boolean bool;
            Boolean bool2;
            String str;
            String str2;
            Long l;
            int i;
            Boolean bool3;
            Boolean bool4;
            Boolean bool5;
            Boolean bool6;
            String str3;
            int i2;
            boolean z;
            boolean z2;
            long j;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            long j2;
            long j3;
            int i3;
            int i4;
            int i5;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                long jD2 = cVarB.d(serialDescriptor, 1);
                int iE = cVarB.e(serialDescriptor, 2);
                int iE2 = cVarB.e(serialDescriptor, 3);
                boolean zC = cVarB.C(serialDescriptor, 4);
                boolean zC2 = cVarB.C(serialDescriptor, 5);
                String strH = cVarB.h(serialDescriptor, 6);
                String strH2 = cVarB.h(serialDescriptor, 7);
                long jD3 = cVarB.d(serialDescriptor, 8);
                String strH3 = cVarB.h(serialDescriptor, 9);
                String strH4 = cVarB.h(serialDescriptor, 10);
                String strH5 = cVarB.h(serialDescriptor, 11);
                String strH6 = cVarB.h(serialDescriptor, 12);
                Long l2 = (Long) cVarB.y(serialDescriptor, 13, i0.a, (Object) null);
                Y0 y0 = Y0.a;
                String str10 = (String) cVarB.y(serialDescriptor, 14, y0, (Object) null);
                String str11 = (String) cVarB.y(serialDescriptor, 15, y0, (Object) null);
                JsonObject jsonObject2 = (JsonObject) cVarB.y(serialDescriptor, 16, E.a, (Object) null);
                i iVar = i.a;
                Boolean bool7 = (Boolean) cVarB.y(serialDescriptor, 17, iVar, (Object) null);
                String str12 = (String) cVarB.y(serialDescriptor, 18, y0, (Object) null);
                Boolean bool8 = (Boolean) cVarB.y(serialDescriptor, 19, iVar, (Object) null);
                Boolean bool9 = (Boolean) cVarB.y(serialDescriptor, 20, iVar, (Object) null);
                Boolean bool10 = (Boolean) cVarB.y(serialDescriptor, 21, iVar, (Object) null);
                Boolean bool11 = (Boolean) cVarB.y(serialDescriptor, 22, iVar, (Object) null);
                str3 = str12;
                bool5 = bool9;
                bool3 = (Boolean) cVarB.y(serialDescriptor, 23, iVar, (Object) null);
                i = 16777215;
                z = zC;
                str6 = strH3;
                z2 = zC2;
                j = jD2;
                str8 = strH5;
                str7 = strH4;
                str9 = strH6;
                str5 = strH2;
                str4 = strH;
                bool6 = bool8;
                bool = bool7;
                jsonObject = jsonObject2;
                str = str11;
                str2 = str10;
                l = l2;
                i3 = iE;
                j2 = jD;
                j3 = jD3;
                i2 = iE2;
                bool2 = bool10;
                bool4 = bool11;
            } else {
                boolean z3 = true;
                int iE3 = 0;
                boolean zC3 = false;
                JsonObject jsonObject3 = null;
                Boolean bool12 = null;
                Boolean bool13 = null;
                String str13 = null;
                String str14 = null;
                Boolean bool14 = null;
                Boolean bool15 = null;
                Boolean bool16 = null;
                Boolean bool17 = null;
                String str15 = null;
                String strH7 = null;
                String strH8 = null;
                String strH9 = null;
                String strH10 = null;
                String strH11 = null;
                String strH12 = null;
                long jD4 = 0;
                long jD5 = 0;
                long jD6 = 0;
                int i6 = 0;
                int iE4 = 0;
                boolean zC4 = false;
                Long l3 = null;
                while (z3) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            i4 = iE3;
                            z3 = false;
                            iE3 = i4;
                            break;
                        case 0:
                            i4 = iE3;
                            jD5 = cVarB.d(serialDescriptor, 0);
                            i6 |= 1;
                            iE3 = i4;
                            break;
                        case 1:
                            i4 = iE3;
                            jD4 = cVarB.d(serialDescriptor, 1);
                            i6 |= 2;
                            iE3 = i4;
                            break;
                        case 2:
                            i6 |= 4;
                            iE3 = cVarB.e(serialDescriptor, 2);
                            break;
                        case 3:
                            i4 = iE3;
                            iE4 = cVarB.e(serialDescriptor, 3);
                            i6 |= 8;
                            iE3 = i4;
                            break;
                        case 4:
                            i4 = iE3;
                            zC4 = cVarB.C(serialDescriptor, 4);
                            i6 |= 16;
                            iE3 = i4;
                            break;
                        case 5:
                            i4 = iE3;
                            zC3 = cVarB.C(serialDescriptor, 5);
                            i6 |= 32;
                            iE3 = i4;
                            break;
                        case 6:
                            i4 = iE3;
                            strH7 = cVarB.h(serialDescriptor, 6);
                            i6 |= 64;
                            iE3 = i4;
                            break;
                        case 7:
                            i4 = iE3;
                            strH8 = cVarB.h(serialDescriptor, 7);
                            i6 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            iE3 = i4;
                            break;
                        case 8:
                            i4 = iE3;
                            jD6 = cVarB.d(serialDescriptor, 8);
                            i6 |= 256;
                            iE3 = i4;
                            break;
                        case 9:
                            i4 = iE3;
                            strH9 = cVarB.h(serialDescriptor, 9);
                            i6 |= 512;
                            iE3 = i4;
                            break;
                        case 10:
                            i4 = iE3;
                            strH10 = cVarB.h(serialDescriptor, 10);
                            i6 |= 1024;
                            iE3 = i4;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            strH11 = cVarB.h(serialDescriptor, 11);
                            i6 |= 2048;
                            iE3 = iE3;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            i4 = iE3;
                            strH12 = cVarB.h(serialDescriptor, 12);
                            i6 |= 4096;
                            iE3 = i4;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            i4 = iE3;
                            l3 = (Long) cVarB.y(serialDescriptor, 13, i0.a, l3);
                            i6 |= 8192;
                            iE3 = i4;
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            i4 = iE3;
                            str14 = (String) cVarB.y(serialDescriptor, 14, Y0.a, str14);
                            i6 |= Op.c.DELETED_ALL_CHAT_TYPE;
                            iE3 = i4;
                            break;
                        case 15:
                            i4 = iE3;
                            str13 = (String) cVarB.y(serialDescriptor, 15, Y0.a, str13);
                            i5 = Op.c.OPENLINK_ILLEGAL_BLIND;
                            i6 |= i5;
                            iE3 = i4;
                            break;
                        case 16:
                            i4 = iE3;
                            jsonObject3 = (JsonObject) cVarB.y(serialDescriptor, 16, E.a, jsonObject3);
                            i5 = 65536;
                            i6 |= i5;
                            iE3 = i4;
                            break;
                        case 17:
                            i4 = iE3;
                            bool12 = (Boolean) cVarB.y(serialDescriptor, 17, i.a, bool12);
                            i5 = 131072;
                            i6 |= i5;
                            iE3 = i4;
                            break;
                        case 18:
                            i4 = iE3;
                            str15 = (String) cVarB.y(serialDescriptor, 18, Y0.a, str15);
                            i5 = 262144;
                            i6 |= i5;
                            iE3 = i4;
                            break;
                        case 19:
                            i4 = iE3;
                            bool17 = (Boolean) cVarB.y(serialDescriptor, 19, i.a, bool17);
                            i5 = 524288;
                            i6 |= i5;
                            iE3 = i4;
                            break;
                        case 20:
                            i4 = iE3;
                            bool16 = (Boolean) cVarB.y(serialDescriptor, 20, i.a, bool16);
                            i5 = 1048576;
                            i6 |= i5;
                            iE3 = i4;
                            break;
                        case 21:
                            i4 = iE3;
                            bool13 = (Boolean) cVarB.y(serialDescriptor, 21, i.a, bool13);
                            i5 = 2097152;
                            i6 |= i5;
                            iE3 = i4;
                            break;
                        case 22:
                            i4 = iE3;
                            bool15 = (Boolean) cVarB.y(serialDescriptor, 22, i.a, bool15);
                            i5 = 4194304;
                            i6 |= i5;
                            iE3 = i4;
                            break;
                        case 23:
                            i4 = iE3;
                            bool14 = (Boolean) cVarB.y(serialDescriptor, 23, i.a, bool14);
                            i5 = 8388608;
                            i6 |= i5;
                            iE3 = i4;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                jsonObject = jsonObject3;
                bool = bool12;
                bool2 = bool13;
                str = str13;
                str2 = str14;
                l = l3;
                i = i6;
                bool3 = bool14;
                bool4 = bool15;
                bool5 = bool16;
                bool6 = bool17;
                str3 = str15;
                i2 = iE4;
                z = zC4;
                z2 = zC3;
                j = jD4;
                str4 = strH7;
                str5 = strH8;
                str6 = strH9;
                str7 = strH10;
                str8 = strH11;
                str9 = strH12;
                j2 = jD5;
                j3 = jD6;
                i3 = iE3;
            }
            cVarB.c(serialDescriptor);
            return new UserDto(i, j2, j, i3, i2, z, z2, str4, str5, j3, str6, str7, str8, str9, l, str2, str, jsonObject, bool, str3, bool6, bool5, bool2, bool4, bool3, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, UserDto value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            UserDto.y(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = i0.a;
            KSerializer<?> kSerializer2 = i.a;
            KSerializer<?> kSerializer3 = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer3);
            KSerializer<?> kSerializerU3 = Ny0.a.u(kSerializer3);
            KSerializer<?> kSerializerU4 = Ny0.a.u(E.a);
            KSerializer<?> kSerializerU5 = Ny0.a.u(kSerializer2);
            KSerializer<?> kSerializerU6 = Ny0.a.u(kSerializer3);
            KSerializer<?> kSerializerU7 = Ny0.a.u(kSerializer2);
            KSerializer<?> kSerializerU8 = Ny0.a.u(kSerializer2);
            KSerializer<?> kSerializerU9 = Ny0.a.u(kSerializer2);
            KSerializer<?> kSerializerU10 = Ny0.a.u(kSerializer2);
            KSerializer<?> kSerializerU11 = Ny0.a.u(kSerializer2);
            X x = X.a;
            return new KSerializer[]{kSerializer, kSerializer, x, x, kSerializer2, kSerializer2, kSerializer3, kSerializer3, kSerializer, kSerializer3, kSerializer3, kSerializer3, kSerializer3, kSerializerU, kSerializerU2, kSerializerU3, kSerializerU4, kSerializerU5, kSerializerU6, kSerializerU7, kSerializerU8, kSerializerU9, kSerializerU10, kSerializerU11};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ UserDto(int i, long j, long j2, int i2, int i3, boolean z, boolean z2, String str, String str2, long j3, String str3, String str4, String str5, String str6, Long l, String str7, String str8, JsonObject jsonObject, Boolean bool, String str9, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, T0 t0) {
        if (8191 != (i & 8191)) {
            E0.b(i, 8191, a.a.getDescriptor());
        }
        this.userId = j;
        this.accountId = j2;
        this.userType = i2;
        this.type = i3;
        this.suspended = z;
        this.memorial = z2;
        this.nickName = str;
        this.statusMessage = str2;
        this.screenToken = j3;
        this.profileImageUrl = str3;
        this.fullProfileImageUrl = str4;
        this.originalProfileImageUrl = str5;
        this.phoneNumber = str6;
        if ((i & 8192) == 0) {
            this.directChatId = null;
        } else {
            this.directChatId = l;
        }
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.uuid = null;
        } else {
            this.uuid = str7;
        }
        if ((32768 & i) == 0) {
            this.accessPermit = null;
        } else {
            this.accessPermit = str8;
        }
        if ((65536 & i) == 0) {
            this.ext = null;
        } else {
            this.ext = jsonObject;
        }
        if ((131072 & i) == 0) {
            this.verifiedCreator = null;
        } else {
            this.verifiedCreator = bool;
        }
        if ((262144 & i) == 0) {
            this.friendNickName = null;
        } else {
            this.friendNickName = str9;
        }
        if ((524288 & i) == 0) {
            this.favorite = null;
        } else {
            this.favorite = bool2;
        }
        if ((1048576 & i) == 0) {
            this.hidden = null;
        } else {
            this.hidden = bool3;
        }
        if ((2097152 & i) == 0) {
            this.suspectedImpostor = null;
        } else {
            this.suspectedImpostor = bool4;
        }
        if ((4194304 & i) == 0) {
            this.purged = null;
        } else {
            this.purged = bool5;
        }
        if ((i & 8388608) == 0) {
            this.feedHidden = null;
        } else {
            this.feedHidden = bool6;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void y(UserDto self, d output, SerialDescriptor serialDesc) {
        output.s(serialDesc, 0, self.userId);
        output.s(serialDesc, 1, self.accountId);
        output.l(serialDesc, 2, self.userType);
        output.l(serialDesc, 3, self.type);
        output.m(serialDesc, 4, self.suspended);
        output.m(serialDesc, 5, self.memorial);
        output.n(serialDesc, 6, self.nickName);
        output.n(serialDesc, 7, self.statusMessage);
        output.s(serialDesc, 8, self.screenToken);
        output.n(serialDesc, 9, self.profileImageUrl);
        output.n(serialDesc, 10, self.fullProfileImageUrl);
        output.n(serialDesc, 11, self.originalProfileImageUrl);
        output.n(serialDesc, 12, self.phoneNumber);
        if (output.o(serialDesc, 13) || self.directChatId != null) {
            output.z(serialDesc, 13, i0.a, self.directChatId);
        }
        if (output.o(serialDesc, 14) || self.uuid != null) {
            output.z(serialDesc, 14, Y0.a, self.uuid);
        }
        if (output.o(serialDesc, 15) || self.accessPermit != null) {
            output.z(serialDesc, 15, Y0.a, self.accessPermit);
        }
        if (output.o(serialDesc, 16) || self.ext != null) {
            output.z(serialDesc, 16, E.a, self.ext);
        }
        if (output.o(serialDesc, 17) || self.verifiedCreator != null) {
            output.z(serialDesc, 17, i.a, self.verifiedCreator);
        }
        if (output.o(serialDesc, 18) || self.friendNickName != null) {
            output.z(serialDesc, 18, Y0.a, self.friendNickName);
        }
        if (output.o(serialDesc, 19) || self.favorite != null) {
            output.z(serialDesc, 19, i.a, self.favorite);
        }
        if (output.o(serialDesc, 20) || self.hidden != null) {
            output.z(serialDesc, 20, i.a, self.hidden);
        }
        if (output.o(serialDesc, 21) || self.suspectedImpostor != null) {
            output.z(serialDesc, 21, i.a, self.suspectedImpostor);
        }
        if (output.o(serialDesc, 22) || self.purged != null) {
            output.z(serialDesc, 22, i.a, self.purged);
        }
        if (!output.o(serialDesc, 23) && self.feedHidden == null) {
            return;
        }
        output.z(serialDesc, 23, i.a, self.feedHidden);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessPermit() {
        return this.accessPermit;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getDirectChatId() {
        return this.directChatId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final JsonObject getExt() {
        return this.ext;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getFavorite() {
        return this.favorite;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDto)) {
            return false;
        }
        UserDto userDto = (UserDto) other;
        return this.userId == userDto.userId && this.accountId == userDto.accountId && this.userType == userDto.userType && this.type == userDto.type && this.suspended == userDto.suspended && this.memorial == userDto.memorial && Intrinsics.e(this.nickName, userDto.nickName) && Intrinsics.e(this.statusMessage, userDto.statusMessage) && this.screenToken == userDto.screenToken && Intrinsics.e(this.profileImageUrl, userDto.profileImageUrl) && Intrinsics.e(this.fullProfileImageUrl, userDto.fullProfileImageUrl) && Intrinsics.e(this.originalProfileImageUrl, userDto.originalProfileImageUrl) && Intrinsics.e(this.phoneNumber, userDto.phoneNumber) && Intrinsics.e(this.directChatId, userDto.directChatId) && Intrinsics.e(this.uuid, userDto.uuid) && Intrinsics.e(this.accessPermit, userDto.accessPermit) && Intrinsics.e(this.ext, userDto.ext) && Intrinsics.e(this.verifiedCreator, userDto.verifiedCreator) && Intrinsics.e(this.friendNickName, userDto.friendNickName) && Intrinsics.e(this.favorite, userDto.favorite) && Intrinsics.e(this.hidden, userDto.hidden) && Intrinsics.e(this.suspectedImpostor, userDto.suspectedImpostor) && Intrinsics.e(this.purged, userDto.purged) && Intrinsics.e(this.feedHidden, userDto.feedHidden);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getFeedHidden() {
        return this.feedHidden;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getFriendNickName() {
        return this.friendNickName;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getFullProfileImageUrl() {
        return this.fullProfileImageUrl;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((Long.hashCode(this.userId) * 31) + Long.hashCode(this.accountId)) * 31) + Integer.hashCode(this.userType)) * 31) + Integer.hashCode(this.type)) * 31) + Boolean.hashCode(this.suspended)) * 31) + Boolean.hashCode(this.memorial)) * 31) + this.nickName.hashCode()) * 31) + this.statusMessage.hashCode()) * 31) + Long.hashCode(this.screenToken)) * 31) + this.profileImageUrl.hashCode()) * 31) + this.fullProfileImageUrl.hashCode()) * 31) + this.originalProfileImageUrl.hashCode()) * 31) + this.phoneNumber.hashCode()) * 31;
        Long l = this.directChatId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.uuid;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessPermit;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonObject jsonObject = this.ext;
        int iHashCode5 = (iHashCode4 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        Boolean bool = this.verifiedCreator;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.friendNickName;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.favorite;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.hidden;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.suspectedImpostor;
        int iHashCode10 = (iHashCode9 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.purged;
        int iHashCode11 = (iHashCode10 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.feedHidden;
        return iHashCode11 + (bool6 != null ? bool6.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Boolean getHidden() {
        return this.hidden;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getMemorial() {
        return this.memorial;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getOriginalProfileImageUrl() {
        return this.originalProfileImageUrl;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getPurged() {
        return this.purged;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getScreenToken() {
        return this.screenToken;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Boolean getSuspectedImpostor() {
        return this.suspectedImpostor;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getSuspended() {
        return this.suspended;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public String toString() {
        return "UserDto(userId=" + this.userId + ", accountId=" + this.accountId + ", userType=" + this.userType + ", type=" + this.type + ", suspended=" + this.suspended + ", memorial=" + this.memorial + ", nickName=" + this.nickName + ", statusMessage=" + this.statusMessage + ", screenToken=" + this.screenToken + ", profileImageUrl=" + this.profileImageUrl + ", fullProfileImageUrl=" + this.fullProfileImageUrl + ", originalProfileImageUrl=" + this.originalProfileImageUrl + ", phoneNumber=" + this.phoneNumber + ", directChatId=" + this.directChatId + ", uuid=" + this.uuid + ", accessPermit=" + this.accessPermit + ", ext=" + this.ext + ", verifiedCreator=" + this.verifiedCreator + ", friendNickName=" + this.friendNickName + ", favorite=" + this.favorite + ", hidden=" + this.hidden + ", suspectedImpostor=" + this.suspectedImpostor + ", purged=" + this.purged + ", feedHidden=" + this.feedHidden + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final int getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final Boolean getVerifiedCreator() {
        return this.verifiedCreator;
    }
}
