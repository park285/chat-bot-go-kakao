package ry0;

import android.content.SharedPreferences;
import com.kakao.talk.application.App;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Ep.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommercePreference.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0018\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR(\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R$\u0010\u001d\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\f\"\u0004\b\u001c\u0010\u000eR$\u0010 \u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000e¨\u0006!"}, d2 = {"LEp/p;", "", "<init>", "()V", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "a", "Landroid/content/SharedPreferences;", "sharedPreferences", "", "value", "d", "()J", "j", "(J)V", "lastClickedBadgeId", "", "e", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "lastUpdateTime", "c", "i", "configLastUpdateTime", "f", "l", "shopperConfig", "g", "bannerConsumed", "b", "h", "bannerLastShown", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0634p {
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SharedPreferences sharedPreferences = App.I.a().getSharedPreferences("KakaoTalk.Commerce.preferences", 0);

    public final long a() {
        return this.sharedPreferences.getLong("banner_consumed_id", 0L);
    }

    public final long b() {
        return this.sharedPreferences.getLong("banner_last_shown_id", 0L);
    }

    public final long c() {
        return this.sharedPreferences.getLong("config_last_update_time", 0L);
    }

    public final long d() {
        return this.sharedPreferences.getLong("last_seen_badge.id", -1L);
    }

    public final String e() {
        return this.sharedPreferences.getString("last_update_time", null);
    }

    public final String f() {
        return this.sharedPreferences.getString("shopper_config", null);
    }

    public final void g(long j) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.i(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong("banner_consumed_id", j);
        editorEdit.apply();
    }

    public final void h(long j) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.i(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong("banner_last_shown_id", j);
        editorEdit.apply();
    }

    public final void i(long j) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.i(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong("config_last_update_time", j);
        editorEdit.apply();
    }

    public final void j(long j) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.i(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong("last_seen_badge.id", j);
        editorEdit.apply();
    }

    public final void k(String str) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.i(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("last_update_time", str);
        editorEdit.apply();
    }

    public final void l(String str) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.i(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("shopper_config", str);
        editorEdit.apply();
    }
}
