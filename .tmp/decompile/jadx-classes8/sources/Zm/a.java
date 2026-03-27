package Zm;

import android.net.Uri;
import com.kakao.talk.bubble.location.LocationAttachment;
import com.kakao.talk.map.common.model.LocationItem;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: LocationUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0016\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0004\u001a\u0013\u0010\u0019\u001a\u00020\u0010*\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/kakao/talk/bubble/location/LocationAttachment;", "locationAttachment", "Landroid/net/Uri;", "c", "(Lcom/kakao/talk/bubble/location/LocationAttachment;)Landroid/net/Uri;", "Lcom/kakao/talk/map/common/model/LocationItem;", "locationItem", "d", "(Lcom/kakao/talk/map/common/model/LocationItem;)Landroid/net/Uri;", "", "latitude", "longitude", "", "hasCid", "", "cid", "Landroid/net/Uri$Builder;", "b", "(DDZJ)Landroid/net/Uri$Builder;", "", "title", "address", "f", "(DDLjava/lang/String;Ljava/lang/String;)Landroid/net/Uri;", "e", "a", "(Landroid/net/Uri$Builder;)Landroid/net/Uri$Builder;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class a {
    public static final Uri.Builder a(Uri.Builder builder) {
        builder.appendQueryParameter("t_src", "kakaotalk");
        builder.appendQueryParameter("t_ch", "chatplus");
        builder.appendQueryParameter("t_obj", "map_send");
        return builder;
    }

    public static final Uri.Builder b(double d, double d2, boolean z, long j) {
        Uri.Builder builderBuildUpon = Uri.parse("kakaomap://look").buildUpon();
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "%f,%f", Arrays.copyOf(new Object[]{Double.valueOf(d), Double.valueOf(d2)}, 2));
        Intrinsics.i(str, "format(...)");
        builderBuildUpon.appendQueryParameter("p", str);
        if (z) {
            builderBuildUpon.appendQueryParameter("id", String.valueOf(j));
            builderBuildUpon.appendQueryParameter("type", "place");
        }
        builderBuildUpon.appendQueryParameter("referrer", "kakaoTalkSendLocation");
        Intrinsics.g(builderBuildUpon);
        return builderBuildUpon;
    }

    public static final Uri c(LocationAttachment locationAttachment) {
        Intrinsics.j(locationAttachment, "locationAttachment");
        Uri uriBuild = a(b(locationAttachment.getLat(), locationAttachment.getLng(), locationAttachment.m(), locationAttachment.getCid())).build();
        Intrinsics.i(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final Uri d(LocationItem locationItem) {
        Intrinsics.j(locationItem, "locationItem");
        Uri uriBuild = b(locationItem.i(), locationItem.j(), locationItem.k(), locationItem.b()).build();
        Intrinsics.i(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final Uri e(LocationAttachment locationAttachment) {
        Uri.Builder builderAppendQueryParameter;
        Intrinsics.j(locationAttachment, "locationAttachment");
        if (locationAttachment.m()) {
            builderAppendQueryParameter = Uri.parse("https://place.map.kakao.com/" + locationAttachment.getCid()).buildUpon();
            Intrinsics.g(builderAppendQueryParameter);
        } else {
            Uri.Builder builderBuildUpon = Uri.parse("https://m.map.kakao.com/actions/detailMapView").buildUpon();
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            Locale locale = Locale.US;
            String str = String.format(locale, "%f", Arrays.copyOf(new Object[]{Double.valueOf(locationAttachment.getLng())}, 1));
            Intrinsics.i(str, "format(...)");
            Uri.Builder builderAppendQueryParameter2 = builderBuildUpon.appendQueryParameter("urlX", str);
            String str2 = String.format(locale, "%f", Arrays.copyOf(new Object[]{Double.valueOf(locationAttachment.getLat())}, 1));
            Intrinsics.i(str2, "format(...)");
            builderAppendQueryParameter = builderAppendQueryParameter2.appendQueryParameter("urlY", str2);
            Intrinsics.g(builderAppendQueryParameter);
        }
        a(builderAppendQueryParameter);
        Uri uriBuild = builderAppendQueryParameter.build();
        Intrinsics.i(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final Uri f(double d, double d2, String str, String str2) {
        Uri.Builder builderBuildUpon = Uri.parse("kakaot://launch").buildUpon();
        builderBuildUpon.appendQueryParameter("page", "search");
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        Locale locale = Locale.US;
        String str3 = String.format(locale, "%f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.i(str3, "format(...)");
        builderBuildUpon.appendQueryParameter("dest_lat", str3);
        String str4 = String.format(locale, "%f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
        Intrinsics.i(str4, "format(...)");
        builderBuildUpon.appendQueryParameter("dest_lng", str4);
        if (str == null || StringsKt__StringsKt.z0(str)) {
            str = (str2 == null || StringsKt__StringsKt.z0(str2)) ? "" : str2;
        }
        if (str != null && !StringsKt__StringsKt.z0(str)) {
            builderBuildUpon.appendQueryParameter("dest_name", str);
        }
        builderBuildUpon.appendQueryParameter("ref", "kakaotalk");
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.i(uriBuild, "build(...)");
        return uriBuild;
    }
}
