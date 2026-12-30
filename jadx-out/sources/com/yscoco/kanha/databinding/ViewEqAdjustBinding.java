package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class ViewEqAdjustBinding implements a {
    public final LinearLayout llEq1;
    public final LinearLayout llEq10;
    public final LinearLayout llEq2;
    public final LinearLayout llEq3;
    public final LinearLayout llEq4;
    public final LinearLayout llEq5;
    public final LinearLayout llEq6;
    public final LinearLayout llEq7;
    public final LinearLayout llEq8;
    public final LinearLayout llEq9;
    private final ConstraintLayout rootView;
    public final SeekBar sbEq1;
    public final SeekBar sbEq10;
    public final SeekBar sbEq2;
    public final SeekBar sbEq3;
    public final SeekBar sbEq4;
    public final SeekBar sbEq5;
    public final SeekBar sbEq6;
    public final SeekBar sbEq7;
    public final SeekBar sbEq8;
    public final SeekBar sbEq9;
    public final TextView tvDbHigh;
    public final TextView tvDbMinusTen;
    public final TextView tvDbZero;
    public final TextView tvEq1;
    public final TextView tvEq10;
    public final TextView tvEq2;
    public final TextView tvEq3;
    public final TextView tvEq4;
    public final TextView tvEq5;
    public final TextView tvEq6;
    public final TextView tvEq7;
    public final TextView tvEq8;
    public final TextView tvEq9;

    private ViewEqAdjustBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, SeekBar seekBar4, SeekBar seekBar5, SeekBar seekBar6, SeekBar seekBar7, SeekBar seekBar8, SeekBar seekBar9, SeekBar seekBar10, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13) {
        this.rootView = constraintLayout;
        this.llEq1 = linearLayout;
        this.llEq10 = linearLayout2;
        this.llEq2 = linearLayout3;
        this.llEq3 = linearLayout4;
        this.llEq4 = linearLayout5;
        this.llEq5 = linearLayout6;
        this.llEq6 = linearLayout7;
        this.llEq7 = linearLayout8;
        this.llEq8 = linearLayout9;
        this.llEq9 = linearLayout10;
        this.sbEq1 = seekBar;
        this.sbEq10 = seekBar2;
        this.sbEq2 = seekBar3;
        this.sbEq3 = seekBar4;
        this.sbEq4 = seekBar5;
        this.sbEq5 = seekBar6;
        this.sbEq6 = seekBar7;
        this.sbEq7 = seekBar8;
        this.sbEq8 = seekBar9;
        this.sbEq9 = seekBar10;
        this.tvDbHigh = textView;
        this.tvDbMinusTen = textView2;
        this.tvDbZero = textView3;
        this.tvEq1 = textView4;
        this.tvEq10 = textView5;
        this.tvEq2 = textView6;
        this.tvEq3 = textView7;
        this.tvEq4 = textView8;
        this.tvEq5 = textView9;
        this.tvEq6 = textView10;
        this.tvEq7 = textView11;
        this.tvEq8 = textView12;
        this.tvEq9 = textView13;
    }

    public static ViewEqAdjustBinding bind(View view) {
        int i3 = R.id.ll_eq_1;
        LinearLayout linearLayout = (LinearLayout) e.g(view, i3);
        if (linearLayout != null) {
            i3 = R.id.ll_eq_10;
            LinearLayout linearLayout2 = (LinearLayout) e.g(view, i3);
            if (linearLayout2 != null) {
                i3 = R.id.ll_eq_2;
                LinearLayout linearLayout3 = (LinearLayout) e.g(view, i3);
                if (linearLayout3 != null) {
                    i3 = R.id.ll_eq_3;
                    LinearLayout linearLayout4 = (LinearLayout) e.g(view, i3);
                    if (linearLayout4 != null) {
                        i3 = R.id.ll_eq_4;
                        LinearLayout linearLayout5 = (LinearLayout) e.g(view, i3);
                        if (linearLayout5 != null) {
                            i3 = R.id.ll_eq_5;
                            LinearLayout linearLayout6 = (LinearLayout) e.g(view, i3);
                            if (linearLayout6 != null) {
                                i3 = R.id.ll_eq_6;
                                LinearLayout linearLayout7 = (LinearLayout) e.g(view, i3);
                                if (linearLayout7 != null) {
                                    i3 = R.id.ll_eq_7;
                                    LinearLayout linearLayout8 = (LinearLayout) e.g(view, i3);
                                    if (linearLayout8 != null) {
                                        i3 = R.id.ll_eq_8;
                                        LinearLayout linearLayout9 = (LinearLayout) e.g(view, i3);
                                        if (linearLayout9 != null) {
                                            i3 = R.id.ll_eq_9;
                                            LinearLayout linearLayout10 = (LinearLayout) e.g(view, i3);
                                            if (linearLayout10 != null) {
                                                i3 = R.id.sb_eq_1;
                                                SeekBar seekBar = (SeekBar) e.g(view, i3);
                                                if (seekBar != null) {
                                                    i3 = R.id.sb_eq_10;
                                                    SeekBar seekBar2 = (SeekBar) e.g(view, i3);
                                                    if (seekBar2 != null) {
                                                        i3 = R.id.sb_eq_2;
                                                        SeekBar seekBar3 = (SeekBar) e.g(view, i3);
                                                        if (seekBar3 != null) {
                                                            i3 = R.id.sb_eq_3;
                                                            SeekBar seekBar4 = (SeekBar) e.g(view, i3);
                                                            if (seekBar4 != null) {
                                                                i3 = R.id.sb_eq_4;
                                                                SeekBar seekBar5 = (SeekBar) e.g(view, i3);
                                                                if (seekBar5 != null) {
                                                                    i3 = R.id.sb_eq_5;
                                                                    SeekBar seekBar6 = (SeekBar) e.g(view, i3);
                                                                    if (seekBar6 != null) {
                                                                        i3 = R.id.sb_eq_6;
                                                                        SeekBar seekBar7 = (SeekBar) e.g(view, i3);
                                                                        if (seekBar7 != null) {
                                                                            i3 = R.id.sb_eq_7;
                                                                            SeekBar seekBar8 = (SeekBar) e.g(view, i3);
                                                                            if (seekBar8 != null) {
                                                                                i3 = R.id.sb_eq_8;
                                                                                SeekBar seekBar9 = (SeekBar) e.g(view, i3);
                                                                                if (seekBar9 != null) {
                                                                                    i3 = R.id.sb_eq_9;
                                                                                    SeekBar seekBar10 = (SeekBar) e.g(view, i3);
                                                                                    if (seekBar10 != null) {
                                                                                        i3 = R.id.tv_db_high;
                                                                                        TextView textView = (TextView) e.g(view, i3);
                                                                                        if (textView != null) {
                                                                                            i3 = R.id.tv_db_minus_ten;
                                                                                            TextView textView2 = (TextView) e.g(view, i3);
                                                                                            if (textView2 != null) {
                                                                                                i3 = R.id.tv_db_zero;
                                                                                                TextView textView3 = (TextView) e.g(view, i3);
                                                                                                if (textView3 != null) {
                                                                                                    i3 = R.id.tv_eq_1;
                                                                                                    TextView textView4 = (TextView) e.g(view, i3);
                                                                                                    if (textView4 != null) {
                                                                                                        i3 = R.id.tv_eq_10;
                                                                                                        TextView textView5 = (TextView) e.g(view, i3);
                                                                                                        if (textView5 != null) {
                                                                                                            i3 = R.id.tv_eq_2;
                                                                                                            TextView textView6 = (TextView) e.g(view, i3);
                                                                                                            if (textView6 != null) {
                                                                                                                i3 = R.id.tv_eq_3;
                                                                                                                TextView textView7 = (TextView) e.g(view, i3);
                                                                                                                if (textView7 != null) {
                                                                                                                    i3 = R.id.tv_eq_4;
                                                                                                                    TextView textView8 = (TextView) e.g(view, i3);
                                                                                                                    if (textView8 != null) {
                                                                                                                        i3 = R.id.tv_eq_5;
                                                                                                                        TextView textView9 = (TextView) e.g(view, i3);
                                                                                                                        if (textView9 != null) {
                                                                                                                            i3 = R.id.tv_eq_6;
                                                                                                                            TextView textView10 = (TextView) e.g(view, i3);
                                                                                                                            if (textView10 != null) {
                                                                                                                                i3 = R.id.tv_eq_7;
                                                                                                                                TextView textView11 = (TextView) e.g(view, i3);
                                                                                                                                if (textView11 != null) {
                                                                                                                                    i3 = R.id.tv_eq_8;
                                                                                                                                    TextView textView12 = (TextView) e.g(view, i3);
                                                                                                                                    if (textView12 != null) {
                                                                                                                                        i3 = R.id.tv_eq_9;
                                                                                                                                        TextView textView13 = (TextView) e.g(view, i3);
                                                                                                                                        if (textView13 != null) {
                                                                                                                                            return new ViewEqAdjustBinding((ConstraintLayout) view, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, linearLayout9, linearLayout10, seekBar, seekBar2, seekBar3, seekBar4, seekBar5, seekBar6, seekBar7, seekBar8, seekBar9, seekBar10, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static ViewEqAdjustBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewEqAdjustBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.view_eq_adjust, viewGroup, false);
        if (z4) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p1.a
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
