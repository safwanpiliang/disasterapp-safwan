package com.example.safwandisasterapp

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class GridSpacingItemDecoration(
    private val spacing: Int,
    private val includeEdge: Boolean = true
) : RecyclerView.ItemDecoration() {
    override fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: RecyclerView.State) {
        outRect.left = spacing / 2
        outRect.right = spacing / 2
        if (includeEdge) {
            if (parent.getChildAdapterPosition(view) < 2) outRect.top = spacing
            outRect.bottom = spacing
        }
    }
}
