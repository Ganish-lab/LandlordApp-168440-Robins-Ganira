package com.example.navigationuidemo2

package com.example.navigationuidemo2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navView: NavigationView
    private lateinit var toolbar: MaterialToolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val binding = com.example.navigationuidemo2.databinding.ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.lifecycleOwner = this
        val viewModel = androidx.lifecycle.ViewModelProvider(this)[MainViewModel::class.java]
        binding.viewModel = viewModel

        Log.d("LIFECYCLE", "MainActivity - onCreate")

        drawerLayout = binding.drawerLayout
        navView = binding.navView
        toolbar = binding.topAppBar

        // Open drawer when ☰ icon is clicked
        toolbar.setNavigationOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }
        // Handle navigation item selection
        navView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_dashboard -> {
                    Toast.makeText(this, "Dashboard clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_add_tenant -> {
                    val intent = Intent(this, AddTenant::class.java)
                    startActivityForResult(intent, 1)
                    true
                }
                R.id.nav_logout -> {
                    Toast.makeText(this, "Logout clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }.also {
                drawerLayout.closeDrawer(GravityCompat.START)
            }
        }
        // Manual updates for tenant count and Add Tenants button are now handled by data binding
    }

    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "MainActivity - onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "MainActivity - onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LIFECYCLE", "MainActivity - onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LIFECYCLE", "MainActivity - onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("LIFECYCLE", "MainActivity - onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LIFECYCLE", "MainActivity - onDestroy")
    }
}
        Log.d("LIFECYCLE", "MainActivity - onDestroy")
    }
}



//
//| Lifecycle Method | When it's Called                         | Common Use                   |
//| ---------------- | ---------------------------------------- | ---------------------------- |
//| `onCreate()`     | When activity is first created           | Initialize things, set up UI |
//| `onStart()`      | Right before it becomes visible          | Prepare UI updates           |
//| `onResume()`     | Activity is now in foreground            | Resume animations, sensors   |
//| `onPause()`      | Activity is partially obscured           | Pause heavy tasks            |
//| `onStop()`       | Activity no longer visible               | Release resources            |
//| `onDestroy()`    | Activity is finishing or being destroyed | Cleanup                      |
//| `onRestart()`    | After `onStop()`, before `onStart()`     | Re-initialize resources      |



//Drawables Logic


//private lateinit var drawerLayout: DrawerLayout
//private lateinit var navView: NavigationView
//private lateinit var toolbar: MaterialToolbar


//drawerLayout = findViewById(R.id.drawer_layout)
//navView = findViewById(R.id.nav_view)
//toolbar = findViewById(R.id.topAppBar)
//
//// Open drawer when ☰ icon is clicked
//toolbar.setNavigationOnClickListener {
//    drawerLayout.openDrawer(GravityCompat.START)
//}
//// Handle navigation item selection
//navView.setNavigationItemSelectedListener { menuItem ->
//    when (menuItem.itemId) {
//        R.id.nav_dashboard -> {
//            Toast.makeText(this, "Dashboard clicked", Toast.LENGTH_SHORT).show()
//            true
//        }
//        R.id.nav_add_tenant -> {
//            val intent = Intent(this, AddTenant::class.java)
//            startActivityForResult(intent, 1)
//            true
//        }
//        R.id.nav_logout -> {
//            Toast.makeText(this, "Logout clicked", Toast.LENGTH_SHORT).show()
//            true
//        }
//        else -> false
//    }.also {
//        drawerLayout.closeDrawer(GravityCompat.START)
//    }
//}
//
