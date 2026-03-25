package Qr;

import Kr.UserEntity;
import Qr.m;
import Qr.w;
import java.util.Collection;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: compiled from: UserMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006*\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LKr/d;", "LQr/m;", "c", "(LKr/d;)LQr/m;", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "", "b", "(Ljava/util/HashSet;)Ljava/lang/String;", "a", "(Ljava/lang/String;)Ljava/util/HashSet;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class v {
    public static final HashSet<Long> a(String str) {
        Object objB;
        Intrinsics.j(str, "<this>");
        try {
            Result.Companion companion = Result.D;
            JSONArray jSONArray = new JSONArray(str);
            HashSet hashSet = new HashSet();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                hashSet.add(Long.valueOf(jSONArray.getLong(i)));
            }
            objB = Result.b(hashSet);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        HashSet hashSet2 = new HashSet();
        if (Result.g(objB)) {
            objB = hashSet2;
        }
        return (HashSet) objB;
    }

    public static final String b(HashSet<Long> hashSet) {
        Object objB;
        Intrinsics.j(hashSet, "<this>");
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(new JSONArray((Collection) hashSet).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.g(objB)) {
            objB = null;
        }
        return (String) objB;
    }

    public static final m c(UserEntity userEntity) {
        HashSet<Long> hashSet;
        HashSet<Long> hashSet2;
        Intrinsics.j(userEntity, "<this>");
        w.Companion companion = w.INSTANCE;
        w wVarA = companion.a(userEntity.getRelation());
        if (!companion.b(wVarA)) {
            long id = userEntity.getId();
            String nickname = userEntity.getNickname();
            String contactName = userEntity.getContactName();
            String profileImageUrl = userEntity.getProfileImageUrl();
            String str = profileImageUrl == null ? "" : profileImageUrl;
            String fullProfileImageUrl = userEntity.getFullProfileImageUrl();
            String str2 = fullProfileImageUrl == null ? "" : fullProfileImageUrl;
            String originalProfileImageUrl = userEntity.getOriginalProfileImageUrl();
            String str3 = originalProfileImageUrl == null ? "" : originalProfileImageUrl;
            String statusMessage = userEntity.getStatusMessage();
            String str4 = statusMessage == null ? "" : statusMessage;
            Long accountId = userEntity.getAccountId();
            long jLongValue = accountId != null ? accountId.longValue() : 0L;
            String accessPermit = userEntity.getAccessPermit();
            boolean verifiedCreator = userEntity.getVerifiedCreator();
            String countryIso = userEntity.getCountryIso();
            boolean suspended = userEntity.getSuspended();
            boolean memorial = userEntity.getMemorial();
            boolean z = wVarA == w.Deactivated;
            String involvedChatIds = userEntity.getInvolvedChatIds();
            if (involvedChatIds == null || (hashSet = a(involvedChatIds)) == null) {
                hashSet = new HashSet<>();
            }
            return new m.NonFriend(id, nickname, contactName, str, str2, str3, str4, jLongValue, accessPermit, countryIso, suspended, memorial, z, hashSet, verifiedCreator, userEntity.getSuspectedImposter(), userEntity.getPurged());
        }
        long id2 = userEntity.getId();
        String nickname2 = userEntity.getNickname();
        String contactName2 = userEntity.getContactName();
        String profileImageUrl2 = userEntity.getProfileImageUrl();
        String str5 = profileImageUrl2 == null ? "" : profileImageUrl2;
        String fullProfileImageUrl2 = userEntity.getFullProfileImageUrl();
        String str6 = fullProfileImageUrl2 == null ? "" : fullProfileImageUrl2;
        String originalProfileImageUrl2 = userEntity.getOriginalProfileImageUrl();
        String str7 = originalProfileImageUrl2 == null ? "" : originalProfileImageUrl2;
        String statusMessage2 = userEntity.getStatusMessage();
        String str8 = statusMessage2 == null ? "" : statusMessage2;
        Long accountId2 = userEntity.getAccountId();
        long jLongValue2 = accountId2 != null ? accountId2.longValue() : 0L;
        String accessPermit2 = userEntity.getAccessPermit();
        boolean verifiedCreator2 = userEntity.getVerifiedCreator();
        String countryIso2 = userEntity.getCountryIso();
        boolean suspended2 = userEntity.getSuspended();
        boolean memorial2 = userEntity.getMemorial();
        boolean z2 = wVarA == w.Deactivated;
        String involvedChatIds2 = userEntity.getInvolvedChatIds();
        if (involvedChatIds2 == null || (hashSet2 = a(involvedChatIds2)) == null) {
            hashSet2 = new HashSet<>();
        }
        HashSet<Long> hashSet3 = hashSet2;
        String friendNickname = userEntity.getFriendNickname();
        String str9 = friendNickname == null ? "" : friendNickname;
        String phoneNumber = userEntity.getPhoneNumber();
        String phoneticName = userEntity.getPhoneticName();
        Long createdAt = userEntity.getCreatedAt();
        long jLongValue3 = createdAt != null ? createdAt.longValue() : 0L;
        Long newBadgeUpdatedAt = userEntity.getNewBadgeUpdatedAt();
        long jLongValue4 = newBadgeUpdatedAt != null ? newBadgeUpdatedAt.longValue() : 0L;
        Long newBadgeSeenAt = userEntity.getNewBadgeSeenAt();
        long jLongValue5 = newBadgeSeenAt != null ? newBadgeSeenAt.longValue() : 0L;
        Long screenToken = userEntity.getScreenToken();
        return new m.Friend(id2, nickname2, contactName2, str5, str6, str7, str8, jLongValue2, accessPermit2, countryIso2, suspended2, memorial2, z2, hashSet3, verifiedCreator2, str9, phoneNumber, phoneticName, jLongValue3, jLongValue4, jLongValue5, screenToken != null ? screenToken.longValue() : 0L, userEntity.getFavorite(), userEntity.getHidden(), userEntity.getBrandNew());
    }
}
