package Qr;

import Qr.UserAddOrUpdateModel;
import android.content.Context;
import com.kakao.talk.core.user.data.remote.model.UserDto;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: UserAddOrUpdateModelMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LQr/t;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "userDto", "LQr/o;", "b", "(Lcom/kakao/talk/core/user/data/remote/model/UserDto;)LQr/o;", "a", "Landroid/content/Context;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class t {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public t(Context context) {
        Intrinsics.j(context, "context");
        this.context = context;
    }

    public static final boolean c(UserDto userDto) {
        return userDto.getAccessPermit() != null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final UserAddOrUpdateModel b(final UserDto userDto) throws NoWhenBranchMatchedException {
        String str;
        String str2;
        Intrinsics.j(userDto, "userDto");
        long userId = userDto.getUserId();
        long accountId = userDto.getAccountId();
        int userType = userDto.getUserType();
        int type = userDto.getType();
        boolean suspended = userDto.getSuspended();
        boolean memorial = userDto.getMemorial();
        String string = userDto.getType() == w.Deactivated.getValue() ? this.context.getString(Kp.l.J) : StringsKt__StringsKt.K1(userDto.getNickName()).toString();
        Intrinsics.g(string);
        String statusMessage = userDto.getStatusMessage();
        if (statusMessage.length() == 0) {
            statusMessage = null;
        }
        long screenToken = userDto.getScreenToken();
        String profileImageUrl = userDto.getProfileImageUrl();
        String str3 = profileImageUrl.length() == 0 ? null : profileImageUrl;
        String fullProfileImageUrl = userDto.getFullProfileImageUrl();
        String str4 = fullProfileImageUrl.length() == 0 ? null : fullProfileImageUrl;
        String originalProfileImageUrl = userDto.getOriginalProfileImageUrl();
        String str5 = originalProfileImageUrl.length() == 0 ? null : originalProfileImageUrl;
        String phoneNumber = userDto.getPhoneNumber();
        Function0 function0 = new Function0() { // from class: Qr.s
            public final Object invoke() {
                return Boolean.valueOf(t.c(userDto));
            }
        };
        String accessPermit = userDto.getAccessPermit();
        if (accessPermit != null) {
            if (accessPermit.length() == 0) {
                accessPermit = null;
            }
            str = accessPermit;
        } else {
            str = null;
        }
        f fVarA = g.a(function0, str);
        Boolean verifiedCreator = userDto.getVerifiedCreator();
        boolean zBooleanValue = verifiedCreator != null ? verifiedCreator.booleanValue() : false;
        String friendNickName = userDto.getFriendNickName();
        if (friendNickName != null) {
            str2 = friendNickName.length() == 0 ? null : friendNickName;
        } else {
            str2 = null;
        }
        Boolean favorite = userDto.getFavorite();
        boolean zBooleanValue2 = favorite != null ? favorite.booleanValue() : false;
        Boolean hidden = userDto.getHidden();
        boolean zBooleanValue3 = hidden != null ? hidden.booleanValue() : false;
        Boolean suspectedImpostor = userDto.getSuspectedImpostor();
        boolean zBooleanValue4 = suspectedImpostor != null ? suspectedImpostor.booleanValue() : false;
        Boolean purged = userDto.getPurged();
        UserAddOrUpdateModel.User user = new UserAddOrUpdateModel.User(userId, accountId, userType, type, suspended, memorial, string, statusMessage, screenToken, str3, str4, str5, phoneNumber, fVarA, zBooleanValue, str2, zBooleanValue2, zBooleanValue3, zBooleanValue4, purged != null ? purged.booleanValue() : false);
        long userId2 = userDto.getUserId();
        Boolean feedHidden = userDto.getFeedHidden();
        return new UserAddOrUpdateModel(user, new FeedHiddenUserUpdateModel(userId2, feedHidden != null ? feedHidden.booleanValue() : false));
    }
}
