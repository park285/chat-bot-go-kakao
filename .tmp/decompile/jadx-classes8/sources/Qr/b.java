package Qr;

import Kr.BlockedUserEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlockedUserMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LKr/a;", "LQr/a;", "b", "(LKr/a;)LQr/a;", "a", "(LQr/a;)LKr/a;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final BlockedUserEntity a(BlockedUser blockedUser) {
        Intrinsics.j(blockedUser, "<this>");
        long userId = blockedUser.getUserId();
        String nickname = blockedUser.getNickname();
        String profileImageUrl = blockedUser.getProfileImageUrl();
        boolean isProfileBlock = blockedUser.getIsProfileBlock();
        boolean isTalkChannel = blockedUser.getIsTalkChannel();
        return new BlockedUserEntity(userId, nickname, profileImageUrl, isProfileBlock ? 1 : 0, isTalkChannel ? 1 : 0, blockedUser.getIsSuspectedImpostor());
    }

    public static final BlockedUser b(BlockedUserEntity blockedUserEntity) {
        boolean z;
        Intrinsics.j(blockedUserEntity, "<this>");
        long userId = blockedUserEntity.getUserId();
        String nickname = blockedUserEntity.getNickname();
        String profileImageUrl = blockedUserEntity.getProfileImageUrl();
        boolean z2 = false;
        if (blockedUserEntity.getBlockType() == 1) {
            z = false;
            z2 = true;
        } else {
            z = false;
        }
        return new BlockedUser(userId, nickname, profileImageUrl, z2, blockedUserEntity.getUserType() != 1 ? z : true, blockedUserEntity.getIsSuspectedImpostor());
    }
}
