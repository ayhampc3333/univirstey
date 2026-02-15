package com.example.testandtgreb

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.myitem.view.*

class customadapter(context: Context,  private var objects: ArrayList<out String>, private var img :ArrayList<out Int>) :
    ArrayAdapter<String>(context, R.layout.myitem, objects) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var l:LayoutInflater=LayoutInflater.from(context)
        var custom:View=l.inflate(R.layout.myitem,parent,false)
       custom.textView.text=objects[position]
        custom.imageView.setImageResource(img[position])
        custom.delet.setOnClickListener {
            img.removeAt(position)
            objects.removeAt(position)
                notifyDataSetInvalidated()
        }

        return custom
    }




}