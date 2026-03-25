package Kp;

import Kp.d;
import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import ry0.C1075L;

/* JADX INFO: compiled from: Config.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\t\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0016\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0016\u0010\u0018\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0016\u0010\u001a\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0010R\u0017\u0010\u001c\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u0005\u0010\u0011¨\u0006\u001d"}, d2 = {"LKp/a;", "", "<init>", "()V", "", "b", "Z", "isNotMarketNorRealBuild", "Landroid/graphics/Bitmap$CompressFormat;", "c", "Landroid/graphics/Bitmap$CompressFormat;", "a", "()Landroid/graphics/Bitmap$CompressFormat;", "MESSAGE_THUMBNAIL_COMPRESS_FORMAT", "", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "PUBLIC_KEY", "e", "KAKAO_AGIT_HOST_1", "f", "KAKAO_AGIT_HOST_2", "g", "KAKAO_AGIT_HOST_3", "h", "PLAY_STORE_HOST", "i", "PLUS_FRIEND_MANAGER_PACKAGE", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @JvmField
    public static final boolean isNotMarketNorRealBuild;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Bitmap.CompressFormat MESSAGE_THUMBNAIL_COMPRESS_FORMAT;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final String PUBLIC_KEY;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @JvmField
    public static String KAKAO_AGIT_HOST_1;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @JvmField
    public static String KAKAO_AGIT_HOST_2;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @JvmField
    public static String KAKAO_AGIT_HOST_3;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @JvmField
    public static String PLAY_STORE_HOST;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final String PLUS_FRIEND_MANAGER_PACKAGE;
    public static final int j;

    /* JADX INFO: renamed from: Kp.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Config.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0071a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.Sandbox.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    static {
        d.Companion companion = d.INSTANCE;
        isNotMarketNorRealBuild = companion.a() != d.Real;
        MESSAGE_THUMBNAIL_COMPRESS_FORMAT = Bitmap.CompressFormat.JPEG;
        PUBLIC_KEY = C1075L.a("KwAnJgg6DAg4VA8EWSMRJmg/SQsjIjYqJwx9dTAgXAR7PX4nKAImIjkWdgorHmEeECsWPQA7KkJyDk8eZSc/E3ICDhsRDzl8Ix8AdzwGOgoaMgJZCxMaAA0gBGRVDw0LCGc0PBAJXBcJHSomGWkETT5hExweO2oAHgABaQtRYmsUGAcBCRtiBzR0F0IdPRpGG11SC1MuJQEIHjBSAU9/YCAiTj0DPU9KAR8hWn8lMxYFVmYNCQ0GXSgwKikxASwAP0UmB2QaFTY8fAoWGgMkOwdBIDIRHiAbHBY6HBI3Dg4WKQJCKz81IgZqNAM4U3smVgNhNh85DykRHD8sIhtWSlY8OxlAOWR7PFYEJx4hPBRVNCQKdys1JV4hWzFSOFQXBlERFQE5O1pfIll7QwgASisAJCEgIwMaI3taeAQLaCY5fTUzAAYrYCsjXC0PfWEeK1ApHwRSESNwNydaEkl2EVw7aTJ1bCM7eDptODkVKh8WJ0QeRipAah8lWyQbQX4xVzwnB3ITBXY=", "fIndAPMFz3du1HxaQHyIbsslfM26qqdE6t7ekemaxG3KEsUNrsbQbwot1mdNTDfxE3eNHHuEvUQAuwKLpPF8qULDGbaSgwJh1WlNRXhOZYSQ63O4fVJrMB9VvR7FQ743P7WohsQvW7a8hgPvh7eC7fJqIPV44yTSfMaYtXd9ELY04PVAN84lZBSvCZiyR1GtSreBKYRlJEalnGkburPYSqdaHFBnunMGWonmQMoWUXapYxKhnT6NiXyZPqJDCKn8oqXawWS0F4UjrJjw7Nm3DGCB2Fhh4pePM7heKIIc3CoM6kxzxduWbTRlsOq9pSGet7SKThCWHY8xF7XiF9LgU3yFEXEjBb9xnnPB99llLkFNQCFILv1spY7EmLbgirUi6KnC3BD4");
        KAKAO_AGIT_HOST_1 = "agit.daumkakao.com";
        KAKAO_AGIT_HOST_2 = "agit.io";
        KAKAO_AGIT_HOST_3 = "agit.in";
        PLAY_STORE_HOST = "play.google.com";
        PLUS_FRIEND_MANAGER_PACKAGE = C0071a.a[companion.a().ordinal()] == 1 ? "com.kakao.yellowid.sandbox" : "com.kakao.yellowid";
        j = 8;
    }

    public final Bitmap.CompressFormat a() {
        return MESSAGE_THUMBNAIL_COMPRESS_FORMAT;
    }

    public final String b() {
        return PLUS_FRIEND_MANAGER_PACKAGE;
    }

    public final String c() {
        return PUBLIC_KEY;
    }
}
