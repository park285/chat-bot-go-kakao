package jq;

import android.util.SparseArray;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LocoStatus.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\bB\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bC¨\u0006D"}, d2 = {"Ljq/m;", "", "", "status", "<init>", "(Ljava/lang/String;II)V", "I", "getStatus", "()I", "Companion", "a", "Undefined", "SecretChatUnderMaintenance", "UnderMaintenance", "Banned", "PubKeyRenewalRequired", "SKeyExpired", "ChatOnTooLate", "ExpiredAccessToken", "OpenLinkDuplicatedCardId", "OpenLinkAllMentionDisabled", "OpenLinkWriteTps", "OpenLinkBlinded", "OpenLinkTimeChatUnauthorized", "OpenLinkViolated", "OpenLinkUnableKickDelByReported", "OpenLinkUnableKickDelAlreadyDelete", "OpenLinkNeedRejoin", "OpenLinkMuteMember", "OpenLinkBlindChatMember", "OpenLinkReportChat", "OpenLinkExceedReceiverLeft", "OpenLinkKickedMember", "OpenLinkFreeze", "OpenLinkExpiredTicket", "OpenLinkInvalidPasscode", "OpenLinkExceedMultiChatMemberLimit", "OpenLinkUnauthorized", "OpenLinkExceedCreateLinkLimit", "OpenLinkExceedDirectChatLimit", "OpenLinkInactive", "OpenLinkNotFound", "DirectChatNoPeer", "Fail", "BackgroundLoginRestrict", "ExceedBlockedSize", "ChatNotFound", "OpenLinkCreateThrottleStronglyDown", "OpenLinkJoinThrottleStronglyDown", "DisabledOpenLinkJoin", "DisabledOpenLinkByRule", "OpenLinkIneligibleUser", "OpenLinkUnverifiedIdentityUser", "OpenLinkNoAccountUser", "FilteredIllegalFilming", "PartialFail", "UnableToCreateThumbnail", "NotFoundToken", "SuccessLoginFailLChatList", "InternalServerErrorByBo", "InternalServerErrorByCarriageOrTrailer", "DeletePossibleTimeout", "AlreadyDeletedChatLog", "InvalidDeleteRequest", "InvalidChecksum", "InvalidFile", "InvalidUser", "Success", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class m {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final SparseArray<m> map;
    private final int status;
    public static final m Undefined = new m("Undefined", 0, -999999);
    public static final m SecretChatUnderMaintenance = new m("SecretChatUnderMaintenance", 1, -9798);
    public static final m UnderMaintenance = new m("UnderMaintenance", 2, -9797);
    public static final m Banned = new m("Banned", 3, -997);
    public static final m PubKeyRenewalRequired = new m("PubKeyRenewalRequired", 4, -989);
    public static final m SKeyExpired = new m("SKeyExpired", 5, -988);
    public static final m ChatOnTooLate = new m("ChatOnTooLate", 6, -985);
    public static final m ExpiredAccessToken = new m("ExpiredAccessToken", 7, -950);
    public static final m OpenLinkDuplicatedCardId = new m("OpenLinkDuplicatedCardId", 8, -830);
    public static final m OpenLinkAllMentionDisabled = new m("OpenLinkAllMentionDisabled", 9, -823);
    public static final m OpenLinkWriteTps = new m("OpenLinkWriteTps", 10, -822);
    public static final m OpenLinkBlinded = new m("OpenLinkBlinded", 11, -821);
    public static final m OpenLinkTimeChatUnauthorized = new m("OpenLinkTimeChatUnauthorized", 12, -819);
    public static final m OpenLinkViolated = new m("OpenLinkViolated", 13, -818);
    public static final m OpenLinkUnableKickDelByReported = new m("OpenLinkUnableKickDelByReported", 14, -817);
    public static final m OpenLinkUnableKickDelAlreadyDelete = new m("OpenLinkUnableKickDelAlreadyDelete", 15, -816);
    public static final m OpenLinkNeedRejoin = new m("OpenLinkNeedRejoin", 16, -815);
    public static final m OpenLinkMuteMember = new m("OpenLinkMuteMember", 17, -814);
    public static final m OpenLinkBlindChatMember = new m("OpenLinkBlindChatMember", 18, -813);
    public static final m OpenLinkReportChat = new m("OpenLinkReportChat", 19, -812);
    public static final m OpenLinkExceedReceiverLeft = new m("OpenLinkExceedReceiverLeft", 20, -811);
    public static final m OpenLinkKickedMember = new m("OpenLinkKickedMember", 21, -810);
    public static final m OpenLinkFreeze = new m("OpenLinkFreeze", 22, -809);
    public static final m OpenLinkExpiredTicket = new m("OpenLinkExpiredTicket", 23, -808);
    public static final m OpenLinkInvalidPasscode = new m("OpenLinkInvalidPasscode", 24, -807);
    public static final m OpenLinkExceedMultiChatMemberLimit = new m("OpenLinkExceedMultiChatMemberLimit", 25, -806);
    public static final m OpenLinkUnauthorized = new m("OpenLinkUnauthorized", 26, -805);
    public static final m OpenLinkExceedCreateLinkLimit = new m("OpenLinkExceedCreateLinkLimit", 27, -804);
    public static final m OpenLinkExceedDirectChatLimit = new m("OpenLinkExceedDirectChatLimit", 28, -803);
    public static final m OpenLinkInactive = new m("OpenLinkInactive", 29, -802);
    public static final m OpenLinkNotFound = new m("OpenLinkNotFound", 30, -801);
    public static final m DirectChatNoPeer = new m("DirectChatNoPeer", 31, -703);
    public static final m Fail = new m("Fail", 32, -500);
    public static final m BackgroundLoginRestrict = new m("BackgroundLoginRestrict", 33, -445);
    public static final m ExceedBlockedSize = new m("ExceedBlockedSize", 34, -412);
    public static final m ChatNotFound = new m("ChatNotFound", 35, -401);
    public static final m OpenLinkCreateThrottleStronglyDown = new m("OpenLinkCreateThrottleStronglyDown", 36, -337);
    public static final m OpenLinkJoinThrottleStronglyDown = new m("OpenLinkJoinThrottleStronglyDown", 37, -336);
    public static final m DisabledOpenLinkJoin = new m("DisabledOpenLinkJoin", 38, -333);
    public static final m DisabledOpenLinkByRule = new m("DisabledOpenLinkByRule", 39, -332);
    public static final m OpenLinkIneligibleUser = new m("OpenLinkIneligibleUser", 40, -331);
    public static final m OpenLinkUnverifiedIdentityUser = new m("OpenLinkUnverifiedIdentityUser", 41, -330);
    public static final m OpenLinkNoAccountUser = new m("OpenLinkNoAccountUser", 42, -329);
    public static final m FilteredIllegalFilming = new m("FilteredIllegalFilming", 43, -314);
    public static final m PartialFail = new m("PartialFail", 44, -310);
    public static final m UnableToCreateThumbnail = new m("UnableToCreateThumbnail", 45, -307);
    public static final m NotFoundToken = new m("NotFoundToken", 46, -306);
    public static final m SuccessLoginFailLChatList = new m("SuccessLoginFailLChatList", 47, -305);
    public static final m InternalServerErrorByBo = new m("InternalServerErrorByBo", 48, -301);
    public static final m InternalServerErrorByCarriageOrTrailer = new m("InternalServerErrorByCarriageOrTrailer", 49, -300);
    public static final m DeletePossibleTimeout = new m("DeletePossibleTimeout", 50, -212);
    public static final m AlreadyDeletedChatLog = new m("AlreadyDeletedChatLog", 51, -211);
    public static final m InvalidDeleteRequest = new m("InvalidDeleteRequest", 52, -210);
    public static final m InvalidChecksum = new m("InvalidChecksum", 53, -209);
    public static final m InvalidFile = new m("InvalidFile", 54, -206);
    public static final m InvalidUser = new m("InvalidUser", 55, -1);
    public static final m Success = new m("Success", 56, 0);

    /* JADX INFO: renamed from: jq.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoStatus.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljq/m$a;", "", "<init>", "()V", "", "status", "Ljq/m;", "a", "(I)Ljq/m;", "Landroid/util/SparseArray;", "map", "Landroid/util/SparseArray;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final m a(int status) {
            return (m) m.map.get(status);
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ m[] $values() {
        return new m[]{Undefined, SecretChatUnderMaintenance, UnderMaintenance, Banned, PubKeyRenewalRequired, SKeyExpired, ChatOnTooLate, ExpiredAccessToken, OpenLinkDuplicatedCardId, OpenLinkAllMentionDisabled, OpenLinkWriteTps, OpenLinkBlinded, OpenLinkTimeChatUnauthorized, OpenLinkViolated, OpenLinkUnableKickDelByReported, OpenLinkUnableKickDelAlreadyDelete, OpenLinkNeedRejoin, OpenLinkMuteMember, OpenLinkBlindChatMember, OpenLinkReportChat, OpenLinkExceedReceiverLeft, OpenLinkKickedMember, OpenLinkFreeze, OpenLinkExpiredTicket, OpenLinkInvalidPasscode, OpenLinkExceedMultiChatMemberLimit, OpenLinkUnauthorized, OpenLinkExceedCreateLinkLimit, OpenLinkExceedDirectChatLimit, OpenLinkInactive, OpenLinkNotFound, DirectChatNoPeer, Fail, BackgroundLoginRestrict, ExceedBlockedSize, ChatNotFound, OpenLinkCreateThrottleStronglyDown, OpenLinkJoinThrottleStronglyDown, DisabledOpenLinkJoin, DisabledOpenLinkByRule, OpenLinkIneligibleUser, OpenLinkUnverifiedIdentityUser, OpenLinkNoAccountUser, FilteredIllegalFilming, PartialFail, UnableToCreateThumbnail, NotFoundToken, SuccessLoginFailLChatList, InternalServerErrorByBo, InternalServerErrorByCarriageOrTrailer, DeletePossibleTimeout, AlreadyDeletedChatLog, InvalidDeleteRequest, InvalidChecksum, InvalidFile, InvalidUser, Success};
    }

    static {
        m[] mVarArr$values = $values();
        $VALUES = mVarArr$values;
        $ENTRIES = EnumEntriesKt.a(mVarArr$values);
        INSTANCE = new Companion(null);
        map = new SparseArray<>();
        EnumEntries<m> entries = getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10));
        for (m mVar : entries) {
            map.put(mVar.status, mVar);
            arrayList.add(Unit.a);
        }
    }

    private m(String str, int i, int i2) {
        this.status = i2;
    }

    public static EnumEntries<m> getEntries() {
        return $ENTRIES;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }

    public final int getStatus() {
        return this.status;
    }
}
