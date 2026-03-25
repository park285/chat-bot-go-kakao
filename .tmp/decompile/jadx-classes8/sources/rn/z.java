package rn;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: WeatherSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lrn/z;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultWeatherInfo;", "weatherInfo", "Landroid/view/View;", "view", "", "isMainView", "", "siblingCount", "", "S", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultWeatherInfo;Landroid/view/View;ZI)Ljava/lang/String;", "m", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z extends t {
    public static final String n = "9999";
    public static final HashMap<String, Integer> o = kotlin.collections.w.l(new Pair[]{TuplesKt.a("01L", 2131235361), TuplesKt.a("01M", 2131235362), TuplesKt.a("01S", 2131235363), TuplesKt.a("02L", 2131235364), TuplesKt.a("02M", 2131235365), TuplesKt.a("02S", 2131235366), TuplesKt.a("03L", 2131235367), TuplesKt.a("03M", 2131235368), TuplesKt.a("03S", 2131235369), TuplesKt.a("04L", 2131235370), TuplesKt.a("04M", 2131235371), TuplesKt.a("04S", 2131235372), TuplesKt.a("05L", 2131235373), TuplesKt.a("05M", 2131235374), TuplesKt.a("05S", 2131235375), TuplesKt.a("06L", 2131235376), TuplesKt.a("06M", 2131235377), TuplesKt.a("06S", 2131235378), TuplesKt.a("07L", 2131235379), TuplesKt.a("07M", 2131235380), TuplesKt.a("07S", 2131235381), TuplesKt.a("08L", 2131235382), TuplesKt.a("08M", 2131235383), TuplesKt.a("08S", 2131235384), TuplesKt.a("09L", 2131235385), TuplesKt.a("09M", 2131235386), TuplesKt.a("09S", 2131235387), TuplesKt.a("10L", 2131235389), TuplesKt.a("10M", 2131235390), TuplesKt.a("10S", 2131235391), TuplesKt.a("11L", 2131235392), TuplesKt.a("11M", 2131235393), TuplesKt.a("11S", 2131235394), TuplesKt.a("12L", 2131235395), TuplesKt.a("12M", 2131235396), TuplesKt.a("12S", 2131235397), TuplesKt.a("13L", 2131235398), TuplesKt.a("13M", 2131235399), TuplesKt.a("13S", 2131235400), TuplesKt.a("14L", 2131235401), TuplesKt.a("14M", 2131235402), TuplesKt.a("14S", 2131235403), TuplesKt.a("15L", 2131235404), TuplesKt.a("15M", 2131235405), TuplesKt.a("15S", 2131235406), TuplesKt.a("16L", 2131235407), TuplesKt.a("16M", 2131235408), TuplesKt.a("16S", 2131235409), TuplesKt.a("17L", 2131235410), TuplesKt.a("17M", 2131235411), TuplesKt.a("17S", 2131235412), TuplesKt.a("18L", 2131235413), TuplesKt.a("18M", 2131235414), TuplesKt.a("18S", 2131235415), TuplesKt.a("19L", 2131235416), TuplesKt.a("19M", 2131235417), TuplesKt.a("19S", 2131235418), TuplesKt.a("20L", 2131235420), TuplesKt.a("20M", 2131235421), TuplesKt.a("20S", 2131235422), TuplesKt.a("21L", 2131235423), TuplesKt.a("21M", 2131235424), TuplesKt.a("21S", 2131235425), TuplesKt.a("22L", 2131235426), TuplesKt.a("22M", 2131235427), TuplesKt.a("22S", 2131235428), TuplesKt.a("23L", 2131235429), TuplesKt.a("23M", 2131235430), TuplesKt.a("23S", 2131235431), TuplesKt.a("24L", 2131235432), TuplesKt.a("24M", 2131235433), TuplesKt.a("24S", 2131235434), TuplesKt.a("25L", 2131235435), TuplesKt.a("25M", 2131235436), TuplesKt.a("25S", 2131235437), TuplesKt.a("26L", 2131235438), TuplesKt.a("26M", 2131235439), TuplesKt.a("26S", 2131235440), TuplesKt.a("27L", 2131235441), TuplesKt.a("27M", 2131235442), TuplesKt.a("27S", 2131235443), TuplesKt.a("28L", 2131235370), TuplesKt.a("28M", 2131235371), TuplesKt.a("28S", 2131235372), TuplesKt.a("29L", 2131235379), TuplesKt.a("29M", 2131235380), TuplesKt.a("29S", 2131235381), TuplesKt.a("30L", 2131235382), TuplesKt.a("30M", 2131235383), TuplesKt.a("30S", 2131235384), TuplesKt.a("31L", 2131235385), TuplesKt.a("31M", 2131235386), TuplesKt.a("31S", 2131235387), TuplesKt.a("32L", 2131235392), TuplesKt.a("32M", 2131235393), TuplesKt.a("32S", 2131235394), TuplesKt.a("33L", 2131235395), TuplesKt.a("33M", 2131235396), TuplesKt.a("33S", 2131235397), TuplesKt.a("34L", 2131235401), TuplesKt.a("34M", 2131235402), TuplesKt.a("34S", 2131235403), TuplesKt.a("35L", 2131235404), TuplesKt.a("35M", 2131235405), TuplesKt.a("35S", 2131235406), TuplesKt.a("36L", 2131235410), TuplesKt.a("36M", 2131235411), TuplesKt.a("36S", 2131235412), TuplesKt.a("37L", 2131235413), TuplesKt.a("37M", 2131235414), TuplesKt.a("37S", 2131235415), TuplesKt.a("38L", 2131235416), TuplesKt.a("38M", 2131235417), TuplesKt.a("38S", 2131235418)});
    public static final HashMap<String, String> p = kotlin.collections.w.l(new Pair[]{TuplesKt.a("9999", "#c0c0c0"), TuplesKt.a("01", "#3a9fe5"), TuplesKt.a("02", "#3a9fe5"), TuplesKt.a("05", "#3a9fe5"), TuplesKt.a("03", "#6d8b9e"), TuplesKt.a("06", "#6d8b9e"), TuplesKt.a("10", "#6d8b9e"), TuplesKt.a("16", "#6d8b9e"), TuplesKt.a("04", "#8a95a6"), TuplesKt.a("18", "#8a95a6"), TuplesKt.a("07", "#4d5c72"), TuplesKt.a("08", "#4d5c72"), TuplesKt.a("09", "#4d5c72"), TuplesKt.a("11", "#4d5c72"), TuplesKt.a("12", "#4d5c72"), TuplesKt.a("13", "#4d5c72"), TuplesKt.a("14", "#4d5c72"), TuplesKt.a("15", "#4d5c72"), TuplesKt.a("17", "#4d5c72"), TuplesKt.a("19", "#4d5c72"), TuplesKt.a("20", "#274256"), TuplesKt.a("21", "#274256"), TuplesKt.a("22", "#274256"), TuplesKt.a("23", "#274256"), TuplesKt.a("24", "#274256"), TuplesKt.a("25", "#274256"), TuplesKt.a("26", "#274256"), TuplesKt.a("27", "#274256"), TuplesKt.a("28", "#274256"), TuplesKt.a("29", "#274256"), TuplesKt.a("30", "#274256"), TuplesKt.a("31", "#274256"), TuplesKt.a("32", "#274256"), TuplesKt.a("33", "#274256"), TuplesKt.a("34", "#274256"), TuplesKt.a("35", "#274256"), TuplesKt.a("36", "#274256"), TuplesKt.a("37", "#274256"), TuplesKt.a("38", "#274256")});

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        String placeLabel = searchResultBodyN.getPlaceLabel();
        String time = searchResultBodyN.getTime();
        View childAt = layout.getChildAt(0);
        Intrinsics.g(childAt);
        H(childAt, searchResultBodyN, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1")}));
        ((TextView) layout.findViewById(2131365791)).setText(placeLabel);
        ((TextView) layout.findViewById(2131367144)).setText(time);
        List<SearchResultBody.SearchResultWeatherInfo> listB = searchResultBodyN.B();
        String strS = "";
        if (listB != null) {
            int size = listB.size();
            View viewFindViewById = layout.findViewById(2131365171);
            if (size == 0) {
                viewFindViewById.setVisibility(8);
            } else if (size == 1) {
                View viewInflate = ((ViewStub) layout.findViewById(2131365179)).inflate();
                viewFindViewById.setVisibility(8);
                SearchResultBody.SearchResultWeatherInfo searchResultWeatherInfo = listB.get(0);
                Intrinsics.g(viewInflate);
                strS = S(searchResultWeatherInfo, viewInflate, true, 1);
            } else if (size == 2) {
                viewFindViewById.setVisibility(0);
                int i = 0;
                while (i < 2) {
                    int i2 = i + 1;
                    View viewInflate2 = ((ViewStub) layout.findViewById(getActivity().getResources().getIdentifier("main_weather_stub_m_" + i2, "id", getActivity().getPackageName()))).inflate();
                    SearchResultBody.SearchResultWeatherInfo searchResultWeatherInfo2 = listB.get(i);
                    Intrinsics.g(viewInflate2);
                    String strS2 = S(searchResultWeatherInfo2, viewInflate2, true, 2);
                    if (strS.length() == 0) {
                        strS = strS2;
                    }
                    i = i2;
                }
            }
        }
        List<SearchResultBody.SearchResultWeatherInfo> listC = searchResultBodyN.C();
        if (listC != null) {
            int size2 = listC.size() / 4;
            if (size2 > 0) {
                int[] iArr = {2131366811, 2131366812, 2131366813, 2131366814};
                int i3 = 0;
                while (i3 < size2) {
                    int i4 = i3 + 1;
                    int identifier = getActivity().getResources().getIdentifier("sub_container_" + i4, "id", getActivity().getPackageName());
                    layout.findViewById(getActivity().getResources().getIdentifier("sub_container_divider_" + i4, "id", getActivity().getPackageName())).setVisibility(0);
                    View viewFindViewById2 = layout.findViewById(identifier);
                    viewFindViewById2.setVisibility(0);
                    for (int i5 = 0; i5 < 4; i5++) {
                        View viewInflate3 = ((ViewStub) viewFindViewById2.findViewById(iArr[i5])).inflate();
                        SearchResultBody.SearchResultWeatherInfo searchResultWeatherInfo3 = listC.get((i3 * 4) + i5);
                        Intrinsics.g(viewInflate3);
                        String strS3 = S(searchResultWeatherInfo3, viewInflate3, false, 4);
                        if (strS == null || strS.length() == 0) {
                            strS = strS3;
                        }
                    }
                    i3 = i4;
                }
            }
            int[] iArr2 = {2131366793, 2131366794};
            while (size2 < 2) {
                layout.findViewById(iArr2[size2]).setVisibility(8);
                size2++;
            }
        }
        if (strS.length() == 0) {
            strS = n;
        }
        HashMap<String, String> map = p;
        String str = map.get(strS);
        if (str == null || str.length() == 0) {
            str = map.get(n);
        }
        if (str == null || str.length() == 0) {
            return;
        }
        Drawable drawable = D2.b.getDrawable(getActivity(), i(getAttachment().getFooter()) ? 2131231449 : 2131231448);
        Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
        if (drawableMutate != null) {
            drawableMutate.setColorFilter(Color.parseColor(str), PorterDuff.Mode.MULTIPLY);
        }
        layout.setBackground(drawableMutate);
    }

    public final String S(SearchResultBody.SearchResultWeatherInfo weatherInfo, View view, boolean isMainView, int siblingCount) {
        String title;
        String str;
        TextView textView;
        String icon = weatherInfo.getIcon();
        String temperature = weatherInfo.getTemperature();
        ImageView imageView = (ImageView) view.findViewById(2131367794);
        TextView textView2 = (TextView) view.findViewById(2131367800);
        TextView textView3 = (TextView) view.findViewById(2131366960);
        ImageView imageView2 = (ImageView) view.findViewById(2131366961);
        String ampm = null;
        if (isMainView && siblingCount == 2) {
            title = null;
            ampm = weatherInfo.getAmpm();
        } else {
            title = weatherInfo.getTitle();
        }
        if (ampm != null && !StringsKt__StringsKt.z0(ampm) && (textView = (TextView) view.findViewById(2131362061)) != null) {
            textView.setText(ampm);
        }
        String str2 = n;
        if (Intrinsics.e(icon, str2) || Intrinsics.e(temperature, str2)) {
            if (isMainView) {
                imageView.setImageResource(2131235452);
                if (textView2 != null) {
                    textView2.setText(title);
                    textView2.setTextSize(2, 13.0f);
                }
            } else {
                if (textView2 != null) {
                    textView2.setText(title);
                }
                imageView.setImageResource(2131235453);
                ImageView imageView3 = (ImageView) view.findViewById(2131364465);
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
            }
            textView3.setVisibility(8);
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            return "";
        }
        if (!isMainView) {
            str = (icon == null ? "" : icon) + "S";
        } else if (siblingCount == 2) {
            str = (icon == null ? "" : icon) + "M";
        } else {
            str = (icon == null ? "" : icon) + "L";
        }
        Integer num = o.get(str);
        if (num == null) {
            num = isMainView ? 2131235452 : 2131235453;
        }
        imageView.setImageResource(num.intValue());
        if (title != null && !StringsKt__StringsKt.z0(title) && textView2 != null) {
            textView2.setText(title);
        }
        if (temperature == null || StringsKt__StringsKt.z0(temperature)) {
            textView3.setText(weatherInfo.getDescription());
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        } else {
            textView3.setText(temperature);
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        }
        return icon == null ? "" : icon;
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        layout.addView(getInflater().inflate(2131558989, layout, false));
    }
}
