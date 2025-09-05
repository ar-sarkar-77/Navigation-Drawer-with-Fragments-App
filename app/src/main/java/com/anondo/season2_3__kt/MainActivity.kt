package com.anondo.season2_3__kt

import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    lateinit var nav_View : NavigationView
    lateinit var frameLayout : FrameLayout
    lateinit var material_toolbar : MaterialToolbar
    lateinit var drawerLayout: DrawerLayout
    lateinit var header_image: ImageView
    lateinit var header_name: TextView
    lateinit var header_email: TextView
    lateinit var headerView: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        nav_View = findViewById(R.id.nav_View)
        frameLayout = findViewById(R.id.frameLayout)
        material_toolbar = findViewById(R.id.material_toolbar)
        drawerLayout = findViewById(R.id.main)
        headerView = nav_View.getHeaderView(0)
        header_image = headerView.findViewById(R.id.header_image)
        header_name = headerView.findViewById(R.id.header_name)
        header_email = headerView.findViewById(R.id.header_email)



        val actionBarDrawerToggle = ActionBarDrawerToggle(this@MainActivity , drawerLayout , material_toolbar , R.string.drawer_open , R.string.drawer_close)
        drawerLayout.addDrawerListener(actionBarDrawerToggle)

        nav_View.setNavigationItemSelectedListener {itemMenu ->

            if (itemMenu.itemId==R.id.home){

                frameLayout.removeAllViews()
                val fragmentManager : FragmentManager = supportFragmentManager
                val fragmentTransaction : FragmentTransaction = fragmentManager.beginTransaction()
                fragmentTransaction.add(R.id.frameLayout , HomeFragment())
                fragmentTransaction.commit()

                Toast.makeText(applicationContext , "Home" , Toast.LENGTH_SHORT).show()
                drawerLayout.closeDrawers()

            }else if (itemMenu.itemId==R.id.profile){

                frameLayout.removeAllViews()
                val fragmentManager : FragmentManager = supportFragmentManager
                val fragmentTransaction : FragmentTransaction = fragmentManager.beginTransaction()
                fragmentTransaction.add(R.id.frameLayout , ProfileFragment())
                fragmentTransaction.commit()

                Toast.makeText(applicationContext , "Profile" , Toast.LENGTH_SHORT).show()
                drawerLayout.closeDrawers()

            }else if (itemMenu.itemId==R.id.notification){

                frameLayout.removeAllViews()
                val fragmentManager : FragmentManager = supportFragmentManager
                val fragmentTransaction : FragmentTransaction = fragmentManager.beginTransaction()
                fragmentTransaction.add(R.id.frameLayout , DashboadFragment())
                fragmentTransaction.commit()

                Toast.makeText(applicationContext , "Notification" , Toast.LENGTH_SHORT).show()
                drawerLayout.closeDrawers()

            }else{

                frameLayout.removeAllViews()
                val fragmentManager : FragmentManager = supportFragmentManager
                val fragmentTransaction : FragmentTransaction = fragmentManager.beginTransaction()
                fragmentTransaction.add(R.id.frameLayout , SettingFragment())
                fragmentTransaction.commit()

                Toast.makeText(applicationContext , "Setting" , Toast.LENGTH_SHORT).show()
                drawerLayout.closeDrawers()

            }

            return@setNavigationItemSelectedListener true
        }

        material_toolbar.setOnMenuItemClickListener { item ->

            if (item.itemId==R.id.nav_like){
                Toast.makeText(applicationContext , "Like" , Toast.LENGTH_SHORT).show()
            }else if (item.itemId==R.id.nav_share){
                Toast.makeText(applicationContext , "Share" , Toast.LENGTH_SHORT).show()
            }

                return@setOnMenuItemClickListener false
        }

    }
}